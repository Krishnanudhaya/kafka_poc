/*
package com.learn.kafka.consumer.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class MyKafkaConsumer {

    // Inject your custom ExecutorService
    private final ExecutorService messageProcessingExecutor;

    private final AtomicLong totalProcessingTime = new AtomicLong();

    public MyKafkaConsumer(ExecutorService messageProcessingExecutor) {
        this.messageProcessingExecutor = messageProcessingExecutor;
    }

    @KafkaListener(topics = "test-topic", groupId = "${spring.kafka.consumer.group-id}", containerFactory = "kafkaListenerContainerFactory")
    public void listen(String message) {
        String consumerThreadName = Thread.currentThread().getName();
        long startTime = System.currentTimeMillis();


        System.out.println(consumerThreadName + ": Received message, submitting to executor: " + message);

        // Submit the message processing to your custom ExecutorService
        messageProcessingExecutor.submit(() -> {
            String processingThreadName = Thread.currentThread().getName();
            System.out.println(processingThreadName + ": Processing message: " + message);
            // Simulate some processing time
            try {
                Thread.sleep(500); // Simulate longer processing
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.err.println(processingThreadName + ": Message processing interrupted for: " + message);
            }
            long endTime = System.currentTimeMillis(); // End time
            long timeTaken = endTime - startTime;
            totalProcessingTime.addAndGet(timeTaken); // Accumulate time taken
            System.out.println(processingThreadName + ": Finished processing: " + message);
            System.out.println(processingThreadName + ": Finished processing: " + message + ". Time taken: " + timeTaken + " ms");
            System.out.println("Total time taken by all threads so far: " + totalProcessingTime.get() + " ms");
        });
        System.out.println(consumerThreadName + ": Message submitted, listener thread free.");

    }
}*/
