package kh.edu.istad.restapim2.controller;

import kh.edu.istad.restapim2.dto.UserCreateRequest;
import kh.edu.istad.restapim2.dto.UserResponse;
import kh.edu.istad.restapim2.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponse> getAll() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getById(
            @PathVariable UUID id) {
        return userService.getById(id);
    }

    @PostMapping
    public UserResponse create(
            @RequestBody UserCreateRequest request) {
        return userService.create(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        userService.delete(id);
    }
}