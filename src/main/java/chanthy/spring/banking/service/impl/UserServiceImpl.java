package chanthy.spring.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import chanthy.spring.banking.dto.UserRequest;
import chanthy.spring.banking.dto.UserResponse;
import chanthy.spring.banking.repository.UserRepository;
import chanthy.spring.banking.repository.entity.User;
import chanthy.spring.banking.service.UserService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse createUser(UserRequest request) {
        User user = new User();
        user.setFullName(request.fullName());
        user.setEmail(request.email());
        user.setPhoneNumber(request.phoneNumber());
        user.setCreatedAt(LocalDateTime.now());

        return UserResponse.fromEntity(userRepository.save(user));
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(UserResponse::fromEntity)
                .toList();
    }

    @Override
    public UserResponse getUserById(Long id) {
        return UserResponse.fromEntity(findUserOrThrow(id));
    }

    @Override
    public UserResponse updateUser(Long id, UserRequest request) {
        User existingUser = findUserOrThrow(id);
        existingUser.setFullName(request.fullName());
        existingUser.setEmail(request.email());
        existingUser.setPhoneNumber(request.phoneNumber());

        return UserResponse.fromEntity(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(findUserOrThrow(id));
    }

    private User findUserOrThrow(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found with id: " + id));
    }
}