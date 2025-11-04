package com.wirebuyer.learning_kafka;

import com.wirebuyer.learning_kafka.kafka.Greeting;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {
    private final String TOPIC_NAME = "chat-messages";

    @KafkaListener(topics = TOPIC_NAME, groupId = "foo")
    public void listenGroupTwitch(String message) {
        System.out.println("Received message in group foo=[" + message + "]");
    }

    // normal listener with metadata printed
//    @KafkaListener(topics = TOPIC_NAME, groupId = "test")
//    public void listenWithHeaders(
//            @Payload String message,
//            @Headers Map<String, Object> headers,
//            @Header(KafkaHeaders.RECEIVED_PARTITION)
//            int partition
//    ) {
//        System.out.println("Received message=[" + message + "] " +
//                "with offset=[" + partition + "], " +
//                "and headers=[" + headers + "]"
//        );
//    }

//    // listener for greeting pojo
//    @KafkaListener(topics = TOPIC_NAME, groupId = "pojo")
//    public void listenPojo(Greeting greeting) {
//        System.out.println("Received greeting=[" + greeting + "]");
//    }

    // filtered listener
//    @KafkaListener(topics = TOPIC_NAME, containerFactory = "filterKafkaListenerContainerFactory", groupId = "bar")
//    public void listenWithFilter(String message) {
//        System.out.println("Received message in filtered listener=[" + message + "]");
//    }

    @KafkaListener(topics = "json", groupId = "jsonListener")
    public void greetingListener(Greeting greeting) {
        // process greeting message
        System.out.println("Got greeting in groupId json=[" + greeting + "]");
    }
}