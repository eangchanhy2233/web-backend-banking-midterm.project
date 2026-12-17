package chanthy.spring.banking.dto;


import chanthy.spring.banking.repository.entity.User;

public record UserResponse(
        Long id,
        String fullName,
        String email,
        String phoneNumber
) {

    public static UserResponse fromEntity(User user) {
        return new UserResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber()
        );
    }

}
