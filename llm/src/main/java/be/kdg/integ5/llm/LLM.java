package be.kdg.integ5.llm;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients(basePackages = "be.kdg.integ5.llm")
public class LLM {

    public static void main(String[] args) {
        SpringApplication.run(LLM.class, args);
    }

}
