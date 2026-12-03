
package kh.edu.istad.restapim2.service.impl;

import kh.edu.istad.restapim2.dto.UserCreateRequest;
import kh.edu.istad.restapim2.dto.UserResponse;
import kh.edu.istad.restapim2.mapper.UserMapper;
import kh.edu.istad.restapim2.model.User;
import kh.edu.istad.restapim2.repository.UserRepository;
import kh.edu.istad.restapim2.service.UserService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> getAllWithPaging(
            int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {

        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found."
                        )
                );
    }

    @Override
    public UserResponse create(UserCreateRequest userCreateRequest) {

        // Convert DTO to Entity
        User user = userMapper.mapUserCreateRequestToUser(
                userCreateRequest
        );

        user.setIsActive(true);

        // Save into database
        User savedUser = userRepository.save(user);

        // Convert Entity to DTO
        return userMapper.mapUserToUserResponse(savedUser);
    }

    @Override
    public void delete(UUID id) {

        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found."
            );
        }

        userRepository.deleteById(id);
    }
}
