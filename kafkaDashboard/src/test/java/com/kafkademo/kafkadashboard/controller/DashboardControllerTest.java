package com.kafkademo.kafkadashboard.controller;

import com.kafkademo.kafkadashboard.store.IncomingMessageStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(DashboardController.class)
class DashboardControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IncomingMessageStore messageStore;

    @Test
    void dashboard_root_returnsViewAndModel() throws Exception {
        when(messageStore.getMessagesByTopic()).thenReturn(new LinkedHashMap<>());

        mockMvc.perform(get(DashboardController.PATH_ROOT))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard"))
                .andExpect(model().attributeExists("topicMessages"))
                .andExpect(model().attribute("topicOrder", List.of(
                        "document-uploaded",
                        "mock-process-topic",
                        "finished-processing"
                )));
    }

    @Test
    void dashboard_path_returnsViewAndModel() throws Exception {
        when(messageStore.getMessagesByTopic()).thenReturn(new LinkedHashMap<>());

        mockMvc.perform(get(DashboardController.PATH_DASHBOARD))
                .andExpect(status().isOk())
                .andExpect(view().name("dashboard"))
                .andExpect(model().attributeExists("topicMessages"));
    }

    @Test
    void messagesByTopic_returnsJsonWithTopicKeys() throws Exception {
        Map<String, List<String>> topicmap = new LinkedHashMap<>();
        topicmap.put("document-uploaded", List.of("{\"uploadId\":\"x\"}"));
        topicmap.put("mock-process-topic", List.of());
        topicmap.put("finished-processing", List.of());
        when(messageStore.getMessagesByTopic()).thenReturn(topicmap);

        mockMvc.perform(get(DashboardController.PATH_DASHBOARD_MESSAGES))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.['document-uploaded']").isArray())
                .andExpect(jsonPath("$.['mock-process-topic']").isArray())
                .andExpect(jsonPath("$.['finished-processing']").isArray());
    }
}
