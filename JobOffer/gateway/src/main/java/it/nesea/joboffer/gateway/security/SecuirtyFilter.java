package it.nesea.joboffer.gateway.security;

import lombok.AllArgsConstructor;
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
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@AllArgsConstructor
@Component
public class SecuirtyFilter implements GlobalFilter {

    private SecuirtyConfig securityConfig;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        List<String> freepaths = securityConfig.getFreepaths();
        //TODO: qui prima

        ServerHttpRequest request = exchange.getRequest();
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

        if (userFoundOpt.isEmpty()){
            log.debug("Utente non trovato o password non valida");
            return this.onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        Map<String, List<String>> authUrlList = securityConfig.getAuthUrlList();
        //TODO: e dopo qui

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate().header("user", username).build();
        ServerWebExchange mutatedExchange = exchange.mutate().request(mutatedRequest).build();
        return chain.filter(mutatedExchange);
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus httpStatus) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(httpStatus);
        byte[] bytes = "UNAUTHORIZED".getBytes(StandardCharsets.UTF_8);
        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(bytes);
        return response.writeWith(Flux.just(buffer));
    }
}
