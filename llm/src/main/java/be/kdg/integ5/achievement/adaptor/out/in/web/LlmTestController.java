package be.kdg.integ5.achievement.adaptor.out.in.web;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/llm")
public class LlmTestController {


    private final SimpMessagingTemplate messagingTemplate;

    public LlmTestController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping("/test/websocket")
    public String pushMessageToWebSocket(@RequestParam String message) {
        messagingTemplate.convertAndSend("/topic/llmAnswers", message);
        return "Message pushed to WebSocket: " + message;
    }
}