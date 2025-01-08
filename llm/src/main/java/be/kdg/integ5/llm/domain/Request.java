package be.kdg.integ5.llm.domain;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
public class Request {


    private  String message;

}
