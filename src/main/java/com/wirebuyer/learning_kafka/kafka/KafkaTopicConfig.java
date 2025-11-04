package com.wirebuyer.learning_kafka.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {
    private static final String MESSAGES_TOPIC = "messages";

    @Bean
    public NewTopic topic() {
        return TopicBuilder.name(MESSAGES_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }
}
