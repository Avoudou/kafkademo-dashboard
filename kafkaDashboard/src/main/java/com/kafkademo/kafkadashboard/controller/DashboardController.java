package com.kafkademo.kafkadashboard.controller;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.Map;

@Controller
public class DashboardController {

    public static final String PATH_ROOT = "/";
    public static final String PATH_DASHBOARD = "/dashboard";
    public static final String PATH_DASHBOARD_MESSAGES = "/dashboard/messages";

    private static final List<String> TOPIC_ORDER = List.of(
            "document-uploaded",
            "mock-process-topic",
            "finished-processing"
    );

    private final IncomingMessageStore messageStore;

    public DashboardController(IncomingMessageStore messageStore) {
        this.messageStore = messageStore;
    }

    @GetMapping({PATH_ROOT, PATH_DASHBOARD})
    public String dashboard(Model model) {
        Map<String, List<String>> byTopic = messageStore.getMessagesByTopic();
        TOPIC_ORDER.forEach(topic -> byTopic.putIfAbsent(topic, List.of()));
        model.addAttribute("topicMessages", byTopic);
        model.addAttribute("topicOrder", TOPIC_ORDER);
        return "dashboard";
    }

    @GetMapping(PATH_DASHBOARD_MESSAGES)
    @ResponseBody
    public Map<String, List<String>> messagesByTopic() {
        return  messageStore.getMessagesByTopic();
    }
}
