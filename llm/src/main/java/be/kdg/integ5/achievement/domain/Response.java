package be.kdg.integ5.achievement.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;
@Data
@AllArgsConstructor
public class Response {

    private  String response;
    private  String username;
    private  LocalDateTime requestTime;
}
