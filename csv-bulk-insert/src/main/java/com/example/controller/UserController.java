package com.example.controller;

import com.example.userServices.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/data")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/insert")
    public ResponseEntity<String> insertUsersFromCSV() {
        List<String> resultLogs = userService.processCSV("users_1000.csv", 200, 1000);
        String fullMessage = String.join("\n", resultLogs);
        return ResponseEntity.ok(fullMessage);
    }
}
