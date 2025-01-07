package be.kdg.integ5.llm.domain;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data

@Getter

@Setter
public class Response {

    private  String response;

    private List<String> sources;

    public Response(String response, List<String> sources) {
        this.response = response;
        this.sources = sources;
    }

    public Response() {
    }
}
