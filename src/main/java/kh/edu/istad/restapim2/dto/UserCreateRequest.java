package kh.edu.istad.restapim2.dto;

public record UserCreateRequest(
        String username,
        String password,
        String name
) {
}
