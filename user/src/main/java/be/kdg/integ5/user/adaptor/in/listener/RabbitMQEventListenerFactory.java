package be.kdg.integ5.user.adaptor.in.listener;
import com.rabbitmq.client.ConnectionFactory;
import org.keycloak.Config;
import org.keycloak.events.EventListenerProvider;
import org.keycloak.events.EventListenerProviderFactory;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;

public class RabbitMQEventListenerFactory implements EventListenerProviderFactory {


    private ConnectionFactory factory;

    @Override
    public EventListenerProvider create(KeycloakSession keycloakSession) {
        return new RabbitMQEventListener(factory, keycloakSession);
    }

    @Override
    public void init(Config.Scope config) {
        factory = new ConnectionFactory();
        factory.setHost(config.get("rabbitmqHost", "localhost"));
        factory.setPort(config.getInt("rabbitmqPort", 5672));
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
    }

    @Override
    public void close() {
    }

    @Override
    public String getId() {
        return "rabbitmq-event-listener";
    }
}
