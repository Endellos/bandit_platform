//package be.kdg.integ5.llm.core;
//import be.kdg.integ5.llm.port.in.AnswerLLMUseCase;
//import be.kdg.integ5.llm.port.out.ResponseCretePort;
//import be.kdg.integ5.common.events.sharedKernel.LLMAnsweredEvent;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.messaging.simp.SimpMessagingTemplate;
//import org.springframework.stereotype.Service;
//@Service
//@Slf4j
//public class DefaultAnswerLLMUseCase implements AnswerLLMUseCase {
//
//    private final ResponseCretePort responseCretePort;
//    private final SimpMessagingTemplate messagingTemplate;
//
//
//    public DefaultAnswerLLMUseCase(ResponseCretePort responseCretePort,
//                                   SimpMessagingTemplate messagingTemplate) {
//        this.responseCretePort = responseCretePort;
//        this.messagingTemplate = messagingTemplate;
//    }
//
//    @Override
//    public void answer(LLMAnsweredEvent event) {
//        try {
//            responseCretePort.createResponse(event.answer());
//
//            // Push the answer to the frontend via WebSocket
//            messagingTemplate.convertAndSend("/topic/llmAnswers", event.answer());
//
//            log.info("LLM response successfully sent to WebSocket and saved: {}", event.answer());
//        } catch (Exception e) {
//            log.error("Failed to process LLM response: {}", e.getMessage(), e);
//            // Handle the exception (e.g., retry, notify, etc.)
//        }
//    }
//
//}
