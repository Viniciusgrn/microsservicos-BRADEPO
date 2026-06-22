package com.farmacia.clientes.messaging;

import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("rabbit")
public class ClientesRabbitConfig {

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(RabbitNames.EXCHANGE);
    }

    @Bean
    public Queue descontoQueue() {
        return QueueBuilder.durable(RabbitNames.Q_DESCONTO_CALCULAR).build();
    }

    @Bean
    public Binding descontoBinding(Queue descontoQueue, TopicExchange exchange) {
        return BindingBuilder.bind(descontoQueue).to(exchange).with(RabbitNames.RK_DESCONTO_CALCULAR);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, MessageConverter converter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(converter);
        return template;
    }
}
