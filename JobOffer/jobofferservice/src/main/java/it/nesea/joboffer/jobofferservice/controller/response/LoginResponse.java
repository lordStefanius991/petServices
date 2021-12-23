package it.nesea.joboffer.jobofferservice.controller.response;

import it.nesea.joboffer.common.json.BaseResponse;
import it.nesea.joboffer.jobofferservice.database.model.User;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class LoginResponse extends BaseResponse {
    private User user;
}
