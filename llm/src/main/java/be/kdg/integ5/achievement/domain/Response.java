package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@Getter
@Setter
public class Response {

    private  String response;
    private  LocalDateTime requestTime;
}
