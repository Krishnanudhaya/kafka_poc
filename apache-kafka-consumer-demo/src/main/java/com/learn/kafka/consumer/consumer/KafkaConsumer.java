package com.learn.kafka.consumer.consumer;

import org.apache.logging.log4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class KafkaConsumer {

    private static final Logger logger = org.apache.logging.log4j.LogManager.getLogger(KafkaConsumer.class);

    private static long time = 0;

    @KafkaListener(
            topics = "first_topic",
            groupId = "my-first-application",
            //clientIdPrefix = "krishna-consumer",
            topicPartitions = {
                @org.springframework.kafka.annotation.TopicPartition(topic = "first_topic", partitions = {"1"})
            }
    )
    public void consume(String message){
        long startTime = System.currentTimeMillis();
        logger.info("Date time = "+new Date()+" ; message = " + message );
        long endTime = System.currentTimeMillis();
        logger.info("Time taken to process message: " + (endTime - startTime) + " ms");
        time += (endTime - startTime);
        logger.info("Total time taken by all threads so far: " + time + " ms");
    }
}

