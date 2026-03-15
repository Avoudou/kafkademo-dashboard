package com.kafkademo.kafkadashboard.store;

import org.springframework.stereotype.Component;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class IncomingMessageStore {

    private static final int MAX_MESSAGES_PER_TOPIC = 100;

    private final Map<String, Deque<String>> topicToMessages = new ConcurrentHashMap<>();

    public synchronized void addMessage(String topic, String message) {
        Deque<String> messages = topicToMessages.computeIfAbsent(topic, k -> new ArrayDeque<>());
        messages.addFirst(message);
        while (messages.size() > MAX_MESSAGES_PER_TOPIC) {
            messages.removeLast();
        }
    }

    public synchronized Map<String, List<String>> getMessagesByTopic() {
        Map<String, List<String>> result = new LinkedHashMap<>();
        topicToMessages.forEach((topic, deque) -> result.put(topic, new ArrayList<>(deque)));
        return result;
    }
}
