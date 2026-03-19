package az.bank.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
//    @Value("${spring.kafka.topics.order-events}")
//    private String orderEventsTopic;
//    @Value("${spring.kafka.topics.payment-events}")
//    private String paymentEventsTopic;

    @Bean
    public NewTopic orderEventsTopic() {
        return TopicBuilder.name("orderEvents")
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic paymentEventsTopic() {
        return TopicBuilder.name("paymentEvents")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
