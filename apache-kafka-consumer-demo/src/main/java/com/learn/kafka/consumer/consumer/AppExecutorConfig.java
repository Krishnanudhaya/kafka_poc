/*
package com.learn.kafka.consumer.consumer;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Configuration
public class AppExecutorConfig {

    @Bean(destroyMethod = "shutdown") // Ensure shutdown when application stops
    public ExecutorService messageProcessingExecutor() {
        // Example: A fixed-size thread pool for processing messages
        // Adjust corePoolSize, maxPoolSize, keepAliveTime, and queue as needed
        int corePoolSize = 5;
        int maxPoolSize = 10;
        long keepAliveTime = 60L; // seconds
        int queueCapacity = 1000;

        ThreadPoolExecutor executor = new ThreadPoolExecutor(
                corePoolSize,
                maxPoolSize,
                keepAliveTime,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(queueCapacity),
                Executors.defaultThreadFactory(),
                new ThreadPoolExecutor.CallerRunsPolicy() // Or AbortPolicy, DiscardPolicy, DiscardOldestPolicy
        );
        executor.allowCoreThreadTimeOut(true); // Allow core threads to time out
        return executor;
    }
}*/
