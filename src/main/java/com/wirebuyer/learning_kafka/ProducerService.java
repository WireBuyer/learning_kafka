package com.wirebuyer.learning_kafka;

import com.wirebuyer.learning_kafka.kafka.Greeting;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class ProducerService {

    private final String TOPIC_NAME = "messages";

    // make another template for other value types
    private final KafkaTemplate<String, Greeting> kafkaTemplate;

    public ProducerService(KafkaTemplate<String, Greeting> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
//
//    public void send(String message) {
//        kafkaTemplate.send(TOPIC_NAME, message);
//    }

//    public void sendMessage(String message) {
//        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(TOPIC_NAME, message);
//        future.whenComplete((result, ex) -> {
//            if (ex == null) {
//                System.out.println("Sent message=[" + message +
//                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
//            } else {
//                System.out.println("Unable to send message=[" +
//                        message + "] due to : " + ex.getMessage());
//            }
//        });
//    }

    public void sendGreeting(Greeting greeting) {
        CompletableFuture<SendResult<String, Greeting>> future = kafkaTemplate.send(TOPIC_NAME, greeting);
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println("Sent greeting=[" + greeting +
                        "] with offset=[" + result.getRecordMetadata().offset() + "]");
            } else {
                System.out.println("Unable to send greeting=[" +
                        greeting + "] due to : " + ex.getMessage());
            }
        });


    }
}
