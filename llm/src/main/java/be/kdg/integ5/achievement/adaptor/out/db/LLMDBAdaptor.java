package be.kdg.integ5.achievement.adaptor.out.db;
import be.kdg.integ5.achievement.domain.Response;
import be.kdg.integ5.achievement.port.out.AnswerLoadPosr;
import be.kdg.integ5.achievement.port.out.RequestCreatePort;
import be.kdg.integ5.achievement.port.out.ResponseCretePort;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

@Repository
public class LLMDBAdaptor implements RequestCreatePort, ResponseCretePort, AnswerLoadPosr {

    private final RequestRepository requestRepository;
    private final ResponseRepository responseRepository;

    public LLMDBAdaptor(RequestRepository requestRepository, ResponseRepository responseRepository) {
        this.requestRepository = requestRepository;
        this.responseRepository = responseRepository;
    }

    @Override
    public void createRequest(String question) {
        JpaRequest request = new JpaRequest();
        request.setQuestion(question);
        request.setRequestTime(LocalDateTime.now());
        requestRepository.save(request);
    }


    @Override
    public void createResponse(String response) {
        JpaResponse jpaResponse = new JpaResponse();
        jpaResponse.setResponse(response);
        jpaResponse.setResponseTime(LocalDateTime.now());
        responseRepository.save(jpaResponse);
    }

    @Override
    public Response loadAnswer() {
        JpaResponse jpaResponse = responseRepository.findLatestResponse().orElseThrow();
        return new Response(jpaResponse.getResponse(), jpaResponse.getResponseTime());
    }
}