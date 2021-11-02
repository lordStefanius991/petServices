package it.nesea.joboffer.jobofferservice.controller.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

@ToString(callSuper = true)
@Getter
@Setter
public class ErrorResponse extends BaseResponse{

    @JsonSerialize(using = LocalDateTimeSerializer.class)
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss", timezone = "Europe/Rome")
    private LocalDateTime current;
    private List<String> details;

    public ErrorResponse(String message, List<String> details) {
        super.setMessage(message);
        this.details = details;
        this.current = LocalDateTime.now();
    }
}
