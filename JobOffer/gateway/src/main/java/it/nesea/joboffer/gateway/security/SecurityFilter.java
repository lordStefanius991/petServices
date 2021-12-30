package it.nesea.joboffer.gateway.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.util.JSONPObject;
import it.nesea.joboffer.common.SecurityConfig;
import it.nesea.joboffer.common.json.ErrorResponse;
import lombok.AllArgsConstructor;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.Base64Utils;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.*;

@Slf4j
@AllArgsConstructor
@Component
public class SecurityFilter implements GlobalFilter {

    private SecurityConfig securityConfig;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String inputPath = request.getURI().getPath();
        if (controlFreePath(inputPath)) {
            return chain.filter(exchange);
        }

        log.debug("Inizio autenticazione");
        List<String> authorization = request.getHeaders().get("Authorization");
        if (authorization == null || authorization.isEmpty()){
            log.debug("Header di autenticazione assente");
            return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        String auth = authorization.get(0);
        log.debug(auth);
        String[] authParts = auth.split(" ");
        String decoded = new String(Base64Utils.decode(authParts[1].getBytes(StandardCharsets.UTF_8)));
        log.debug("Decoded: {}", decoded);
        String[] split = decoded.split(":");
        String username = split[0];
        String password = split[1];
        Map<String, List<String>> users = securityConfig.getUsers();
        Optional<Map.Entry<String, List<String>>> userFoundOpt = users.entrySet().stream().filter(u -> {
            String[] userPass = u.getKey().split("_");
            return username.equals(userPass[0]) && password.equals(userPass[1]);
        }).findAny();

        List<String> userRoles;
        if (userFoundOpt.isEmpty()){
            log.debug("Utente non trovato o password non valida");
            return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }else {
            userRoles = userFoundOpt.get().getValue();
            log.debug("Ruoli associati all'utente: {}", userRoles);
        }

        if (!controlAuthPath(inputPath, userRoles)){
            return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate().header("__User-Id", username).build();
        ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();
        return chain.filter(mutatedExchange);
    }

    private boolean controlFreePath(String inputPath) {
        log.debug("Controllo del path: {}", inputPath);
        List<String> freepaths = securityConfig.getFreepaths();
        boolean isSecured = freepaths
                        .stream()
                        .noneMatch(inputPath::contains);
        if (!isSecured) {
            log.debug("Path libero proseguo direttamente");
            return true;
        }
        return false;
    }

    private boolean controlAuthPath(String inputPath, List<String> userRoles){
        Map<String, List<String>> authUrlList = securityConfig.getAuthUrlList();
        Optional<Map.Entry<String, List<String>>> anyPath = authUrlList.entrySet().stream().filter(m -> {
            String path = m.getKey().replace("_", "/");
            return inputPath.contains(path);
        }).findAny();

        if (anyPath.isEmpty()){
            log.debug("Path inesistente");
            return false;
        }else {
            log.debug("Controllo dei ruoli");
            Map.Entry<String, List<String>> entryPath = anyPath.get();
            List<String> roles = entryPath.getValue();
            log.debug("Ruoli associati a questo path: {}", roles);
            Optional<String> anyRoleOpt = roles.stream().filter(userRoles::contains).findAny();
            if (anyRoleOpt.isEmpty()){
                log.debug("Non si dispone dei ruoli necessari per l'utilizzo del servizio");
                return false;
            }
            log.debug("Ruolo trovato: {}", anyRoleOpt.get());
        }
        return true;
    }

    @SneakyThrows
    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus httpStatus) {

        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        response.getHeaders().add("Content-Type", "application/json");

        ErrorResponse errorResponse = new ErrorResponse("Unauthorized", Collections.emptyList());
        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(errorResponse);
        log.trace(json);
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
        return response.writeWith(Flux.just(buffer));
    }
}
