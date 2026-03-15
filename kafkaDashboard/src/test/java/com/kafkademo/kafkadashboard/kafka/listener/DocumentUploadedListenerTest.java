package com.kafkademo.kafkadashboard.kafka.listener;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class DocumentUploadedListenerTest {

    private IncomingMessageStore messageStore;
    private DocumentUploadedListener listener;

    @BeforeEach
    void setUp() {
        messageStore = new IncomingMessageStore();
        listener = new DocumentUploadedListener(messageStore);
    }

    @Test
    void onMessage_storesPayloadUnderTopic() {
        ConsumerRecord<String, String> record = new ConsumerRecord<>(
                "document-uploaded", 0, 0L, "key1", "{\"uploadId\":\"abc\"}"
        );

        listener.onMessage(record);

        Map<String, List<String>> byTopic = messageStore.getMessagesByTopic();
        assertThat(byTopic).containsKey("document-uploaded");
        assertThat(byTopic.get("document-uploaded")).containsExactly("{\"uploadId\":\"abc\"}");
    }
}
