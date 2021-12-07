package it.nesea.joboffer.jobofferservice.util;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AuthenticationPropagation implements Serializable {

    private String userID;
    private String loginStatus;
    private String description;


}
