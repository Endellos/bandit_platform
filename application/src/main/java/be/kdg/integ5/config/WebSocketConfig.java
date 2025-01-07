package be.kdg.integ5.config;

import jakarta.annotation.PostConstruct;
import jakarta.websocket.HandshakeResponse;
import jakarta.websocket.server.HandshakeRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;

import java.util.Map;

@Configuration
@EnableWebSocketMessageBroker
@Order(Ordered.HIGHEST_PRECEDENCE + 99)
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {


    private Logger logger = LoggerFactory.getLogger(WebSocketConfig.class);

    @Value("${frontend.url}")
    private String frontendUrl;

    private static String staticFrontendUrl;

    @PostConstruct
    private void initStaticFrontendUrl() {
        staticFrontendUrl = frontendUrl;
    }


    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        registry.enableSimpleBroker("/user");  // Enable message brokers for topics

        registry.setApplicationDestinationPrefixes("/app");  // Prefix for messages from clients to the server
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/wss")  // Endpoint for WebSocket connection
//                .setAllowedOrigins(frontendUrl)  // Allow the frontend origin
                .setAllowedOrigins("*")  // Allow the frontend origin
                .addInterceptors(new OriginHandshakeInterceptor()); // Custom HandshakeInterceptor
    }

    // Custom HandshakeInterceptor to validate the origin explicitly
    private static class OriginHandshakeInterceptor extends HttpSessionHandshakeInterceptor {

        public boolean beforeHandshake(HandshakeRequest request, HandshakeResponse response,
                                       WebSocketHandler wsHandler, Map<String, Object> attributes) throws Exception {
            String origin = request.getHeaders().get("Origin").get(0);
            // Explicitly check if the origin is allowed

//            TODO: Uncomment this code to enable the check
            return true;
//            return staticFrontendUrl.equals(origin); // Allow handshake
//

// Reject handshake if origin is not allowed
        }
    }
}
