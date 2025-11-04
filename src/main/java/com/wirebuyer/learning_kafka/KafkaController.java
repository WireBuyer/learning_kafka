package com.wirebuyer.learning_kafka;

import com.wirebuyer.learning_kafka.kafka.Greeting;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// rest endpoint that writes to the topic using the producerService class
@RestController
public class KafkaController {

    private final ProducerService producerService;

    public KafkaController(ProducerService producerService) {
        this.producerService = producerService;
    }

//        @GetMapping("/send")
//        public void sendMessage() {
//            // random number generator
//            int randomNum = (int) (Math.random() * 1000);
//            String message = "Message " + randomNum;
//            producerService.sendGreeting();
//        }

    @GetMapping("/send2")
    public void sendPojo() {
        // random number generator
        int randomNum = (int) (Math.random() * 1000);
        String message = "Message " + randomNum;
//            Greeting greeting = new Greeting(message, "spring boot app");
        Greeting greeting = new Greeting();
        greeting.setMsg(message);
        greeting.setName("spring boot app");
        producerService.sendGreeting(greeting);
    }

}
