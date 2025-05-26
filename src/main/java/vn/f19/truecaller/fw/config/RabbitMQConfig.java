package vn.f19.truecaller.fw.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "vlo.exchange";
    public static final String SCORE_QUEUE = "score_queue";
    public static final String SCORE_ROUTING_KEY = "score.calculate";
    public static final String USER_OTP_CREATE = "user.otp.create";
    public static final String USER_OTP_SEND = "user.otp.send";

    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue scoreQueue() {
        return new Queue(SCORE_QUEUE, true);
    }

    @Bean
    public Binding scoreBinding(Queue scoreQueue, DirectExchange exchange) {
        return BindingBuilder.bind(scoreQueue).to(exchange).with(SCORE_ROUTING_KEY);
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
