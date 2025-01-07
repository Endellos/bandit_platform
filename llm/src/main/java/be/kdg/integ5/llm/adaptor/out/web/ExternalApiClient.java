package be.kdg.integ5.llm.adaptor.out.web;


import be.kdg.integ5.llm.domain.Request;
import be.kdg.integ5.llm.domain.Response;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Collections;
import java.util.concurrent.CompletableFuture;

@FeignClient(name = "llm-api",  url = "${llm.url}")
@Component
public interface ExternalApiClient {

    // Define an asynchronous API call using CompletableFuture

    @PostMapping("/chat")
  Response ask(@RequestBody Request message);


}

