package com.learn.kafka.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class InitApp implements CommandLineRunner {

    private static final String TOPIC = "first_topic";

    @Autowired
    KafkaTemplate<String, Book> kafkaTemplate;

    @Override
    public void run(String... args) throws Exception {
        // This method can be used to execute code after the application context is loaded
        System.out.println("Kafka Producer Application has started successfully!");


        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 5000; i++) {
            Book book = new Book();
            book.setIsbn("978-3-16-148410-0+" + i);
            book.setBookName("Kafka for Beginners" + i);
            kafkaTemplate.send(TOPIC, String.valueOf(i), book);
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime - startTime) + " ms");

    }
}
