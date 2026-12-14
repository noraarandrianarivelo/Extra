package patient.service;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

/** Envoie des messages vers RabbitMQ. */
@Service
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Publie un message. Pour la file "patient", utiliser un exchange vide
     * et "patient" comme routing key (exchange par défaut de RabbitMQ).
     */
    public void sendMessage(String exchange, String routingKey, String message) {
        rabbitTemplate.convertAndSend(exchange, routingKey, message);
    }

    /** Envoie directement un message dans la file configurée pour Patient. */
    public void sendMessage(String message) {
        sendMessage("", "patient", message);
    }
}
