package com.farmacia.catalogo.messaging;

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
public class CatalogoRabbitConfig {

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(RabbitNames.EXCHANGE);
    }

    @Bean
    public Queue disponibilidadeQueue() {
        return QueueBuilder.durable(RabbitNames.Q_ESTOQUE_DISPONIBILIDADE).build();
    }

    @Bean
    public Queue baixaQueue() {
        return QueueBuilder.durable(RabbitNames.Q_ESTOQUE_BAIXA).build();
    }

    @Bean
    public Binding disponibilidadeBinding(Queue disponibilidadeQueue, TopicExchange exchange) {
        return BindingBuilder.bind(disponibilidadeQueue).to(exchange).with(RabbitNames.RK_ESTOQUE_DISPONIBILIDADE);
    }

    @Bean
    public Binding baixaBinding(Queue baixaQueue, TopicExchange exchange) {
        return BindingBuilder.bind(baixaQueue).to(exchange).with(RabbitNames.RK_ESTOQUE_BAIXA);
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
