package com.kafkademo.kafkadashboard.kafka.listener;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class MockProcessTopicListenerTest {

    private IncomingMessageStore messageStore;
    private MockProcessTopicListener listener;

    @BeforeEach
    void setUp() {
        messageStore = new IncomingMessageStore();
        listener = new MockProcessTopicListener(messageStore);
    }

    @Test
    void onMessage_storesPayloadUnderTopic() {
        ConsumerRecord<String, String> record = new ConsumerRecord<>(
                "mock-process-topic", 0, 0L, "upload-1", "upload-1"
        );

        listener.onMessage(record);

        Map<String, List<String>> byTopic = messageStore.getMessagesByTopic();
        assertThat(byTopic).containsKey("mock-process-topic");
    }
}
