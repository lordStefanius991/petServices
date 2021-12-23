package it.nesea.joboffer.jobofferservice.controller.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import javax.validation.constraints.NotNull;

@Getter
@Setter
@ToString(exclude = "password")
public class LoginRequest extends BaseRequest{

    @NotNull(message = "priorita.notnull")
    private String username;

    @NotNull(message = "priorita.notnull")
    private String password;
}
