package be.kdg.integ5.user.adaptor.in.listener;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import org.jboss.logging.Logger;
import org.keycloak.events.Event;
import org.keycloak.events.EventType;
import org.keycloak.events.EventListenerProvider;
import org.keycloak.events.admin.AdminEvent;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.UserModel;

import java.util.HashMap;
import java.util.Map;

public class RabbitMQEventListener implements EventListenerProvider {

    private static final Logger logger = Logger.getLogger(RabbitMQEventListener.class);

    private final ConnectionFactory factory;
    private final KeycloakSession session;

    public RabbitMQEventListener(ConnectionFactory factory, KeycloakSession session) {
        this.factory = factory;
        this.session = session;
    }

    @Override
    public void onEvent(Event event) {
        if (event.getType() == EventType.REGISTER) {
            try (Connection connection = factory.newConnection();
                 Channel channel = connection.createChannel()) {

                String userId = event.getUserId();
                UserModel user = session.users().getUserById(session.getContext().getRealm(), userId);

                String username = user.getUsername();
                String email = user.getEmail();
                String firstName = user.getFirstName();
                String lastName = user.getLastName();

                Map<String, Object> message = new HashMap<>();
                message.put("userId", userId);
                message.put("username", username);
                message.put("email", email);
                message.put("firstName", firstName);
                message.put("lastName", lastName);

                channel.exchangeDeclare("signup_exchange", "direct", true);

                channel.basicPublish(
                        "signup_exchange",
                        "signup",
                        null,
                        new ObjectMapper().writeValueAsBytes(message)
                );

                logger.info("Published registration event to RabbitMQ for user: " + username);

            } catch (Exception e) {
                logger.error("Failed to process registration event", e);
            }
        }
    }

    @Override
    public void onEvent(AdminEvent adminEvent, boolean includeRepresentation) {
        // Handle admin events if needed
    }

    @Override
    public void close() {
        // Clean up if necessary
    }
}
