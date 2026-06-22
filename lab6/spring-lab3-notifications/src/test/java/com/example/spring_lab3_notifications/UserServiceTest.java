package com.example.spring_lab3_notifications;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.spring_lab3_notifications.model.dto.UserDto;
import com.example.spring_lab3_notifications.model.entity.User;
import com.example.spring_lab3_notifications.repository.UserRepository;
import com.example.spring_lab3_notifications.service.UserService;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUser() {
        UserDto dto = UserDto.builder()
            .name("John Doe")
            .email("john.doe@example.com")
            .phone("123-456-7890")
            .deviceToken("device-token-123")
            .telegramChatId("123456789")
            .build();

        User savedUser = new User();
        savedUser.setName(dto.getName());
        savedUser.setEmail(dto.getEmail());
        savedUser.setPhone(dto.getPhone());
        savedUser.setTelegramChatId(dto.getTelegramChatId());
        savedUser.setDeviceToken(dto.getDeviceToken());

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.createUser(dto);
        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("john.doe@example.com", result.getEmail());
        assertEquals("123-456-7890", result.getPhone());
        assertEquals("device-token-123", result.getDeviceToken());
        assertEquals("123456789", result.getTelegramChatId());
    }

    @Test //Task 1 of lab6
    void shouldFindUserById() {
        User user = new User();
        user.setId(1L);
        user.setName("John Doe");
        user.setEmail("john.doe@example.com");
        user.setPhone("123-456-7890");
        user.setDeviceToken("device-token-123");
        user.setTelegramChatId("123456789");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        User result = userService.getUserById(1L);
        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("john.doe@example.com", result.getEmail());
        assertEquals("123-456-7890", result.getPhone());
        assertEquals("device-token-123", result.getDeviceToken());
        assertEquals("123456789", result.getTelegramChatId());
    }

    @Test // Task 2 of lab6
    void shouldDeleteUser() {
        Long id = 1L;

        userService.deleteUser(id);

        verify(userRepository, times(1)).deleteById(id);
    }

    @Test // Task 3 of lab5
    void shouldSpyOnList() {
        List<String> list = new ArrayList<>();
        List<String> spyList = spy(list);

        spyList.add("test");

        verify(spyList, times(1)).add("test");
        assertEquals(1, spyList.size());
    }
}
