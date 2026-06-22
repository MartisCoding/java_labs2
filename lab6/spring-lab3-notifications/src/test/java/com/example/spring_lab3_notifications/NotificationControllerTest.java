package com.example.spring_lab3_notifications;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.example.spring_lab3_notifications.controller.NotificationController;
import com.example.spring_lab3_notifications.service.NotificationService;
import com.example.spring_lab3_notifications.service.UserService;

@WebMvcTest(NotificationController.class)
public class NotificationControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    @MockitoBean
    private NotificationService notificationService;

    @Test
    void shouldGetAllNotifications() throws Exception {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/notifications/all")
        ).andExpect(
            MockMvcResultMatchers.status().isOk()
        );
    }
}
