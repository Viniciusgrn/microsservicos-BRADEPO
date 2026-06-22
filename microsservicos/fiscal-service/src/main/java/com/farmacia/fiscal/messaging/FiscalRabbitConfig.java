package com.farmacia.fiscal.messaging;

import com.farmacia.commons.messaging.RabbitNames;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("rabbit")
public class FiscalRabbitConfig {

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(RabbitNames.EXCHANGE);
    }

    @Bean
    public Queue emitirQueue() {
        return QueueBuilder.durable(RabbitNames.Q_FISCAL_EMITIR).build();
    }

    @Bean
    public Binding emitirBinding(Queue emitirQueue, TopicExchange exchange) {
        return BindingBuilder.bind(emitirQueue).to(exchange).with(RabbitNames.RK_FISCAL_EMITIR);
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
