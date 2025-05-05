package vn.f19.truecaller.app.client;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "user_events_exchange";
    public static final String OTP_QUEUE = "otp_queue";
    public static final String SCORE_QUEUE = "score_queue";

    public static final String OTP_ROUTING_KEY = "otp";
    public static final String SCORE_ROUTING_KEY = "score";

    @Bean
    public DirectExchange userEventsExchange() {
        return new DirectExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue otpQueue() {
        return new Queue(OTP_QUEUE, true);
    }

    @Bean
    public Queue scoreQueue() {
        return new Queue(SCORE_QUEUE, true);
    }

    @Bean
    public Binding otpBinding(Queue otpQueue, DirectExchange userEventsExchange) {
        return BindingBuilder.bind(otpQueue).to(userEventsExchange).with(OTP_ROUTING_KEY);
    }

    @Bean
    public Binding scoreBinding(Queue scoreQueue, DirectExchange userEventsExchange) {
        return BindingBuilder.bind(scoreQueue).to(userEventsExchange).with(SCORE_ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }

}
