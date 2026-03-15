package com.kafkademo.kafkadashboard.kafka.listener;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class FinishedProcessingListener {

    private static final Logger log = LoggerFactory.getLogger(FinishedProcessingListener.class);

    private final IncomingMessageStore messageStore;

    public FinishedProcessingListener(IncomingMessageStore messageStore) {
        this.messageStore = messageStore;
    }

    @KafkaListener(topics = "${dashboard.kafka.topic.finished-processing:finished-processing}", groupId = "${dashboard.kafka.consumer-group:dashboard}")
    public void onMessage(ConsumerRecord<String, String> record) {
        messageStore.addMessage(record.topic(), record.value());
        log.debug("Received on {}: key={}, value={}", record.topic(), record.key(), record.value());
    }
}
