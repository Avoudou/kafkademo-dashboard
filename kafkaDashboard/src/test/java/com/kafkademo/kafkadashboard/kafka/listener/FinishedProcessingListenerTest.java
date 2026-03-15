package com.kafkademo.kafkadashboard.kafka.listener;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class FinishedProcessingListenerTest {

    private IncomingMessageStore messageStore;
    private FinishedProcessingListener listener;

    @BeforeEach
    void setUp() {
        messageStore = new IncomingMessageStore();
        listener = new FinishedProcessingListener(messageStore);
    }

    @Test
    void onMessage_storesPayloadUnderTopic() {
        ConsumerRecord<String, String> record = new ConsumerRecord<>(
                "finished-processing", 0, 0L, "upload-1", "{\"uploadId\":\"upload-1\",\"status\":\"done\"}"
        );

        listener.onMessage(record);

        Map<String, List<String>> byTopic = messageStore.getMessagesByTopic();
        assertThat(byTopic).containsKey("finished-processing");
    }
}
