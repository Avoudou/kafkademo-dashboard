package com.kafkademo.kafkadashboard.store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class IncomingMessageStoreTest {

    private IncomingMessageStore store;

    @BeforeEach
    void setUp() {
        store = new IncomingMessageStore();
    }

    @Test
    void addMessage_newestFirst() {
        store.addMessage("topic-a", "first");
        store.addMessage("topic-a", "second");
        store.addMessage("topic-a", "third");

        Map<String, List<String>> byTopic = store.getMessagesByTopic();
        assertThat(byTopic).containsKey("topic-a");
        assertThat(byTopic.get("topic-a")).containsExactly("third", "second", "first");
    }

    @Test
    void addMessage_separateTopics() {
        store.addMessage("topic-a", "a1");
        store.addMessage("topic-b", "b1");
        store.addMessage("topic-a", "a2");

        Map<String, List<String>> byTopic = store.getMessagesByTopic();
        assertThat(byTopic.get("topic-a")).containsExactly("a2", "a1");
        assertThat(byTopic.get("topic-b")).containsExactly("b1");
    }

    @Test
    void addMessage_capsAt100() {
        for (int i = 0; i < 101; i++) {
            store.addMessage("cap-topic", "msg-" + i);
        }

        List<String> messages = store.getMessagesByTopic().get("cap-topic");
        assertThat(messages).hasSize(100);
        assertThat(messages.get(0)).isEqualTo("msg-100");
        assertThat(messages.get(99)).isEqualTo("msg-1");
    }

    @Test
    void getMessagesByTopic_returnsCopy() {
        store.addMessage("t", "one");
        Map<String, List<String>> first = store.getMessagesByTopic();
        Map<String, List<String>> second = store.getMessagesByTopic();

        assertThat(first).isNotSameAs(second);
        assertThat(first.get("t")).isNotSameAs(second.get("t"));
        assertThat(first.get("t")).containsExactly("one");
        assertThat(second.get("t")).containsExactly("one");
    }
}
