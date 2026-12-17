package chanthy.spring.banking.dto;


import chanthy.spring.banking.repository.entity.Customer;

public record CustomerResponse(
        Long id,
        String fullName,
        String email,
        String phoneNumber


) {
    public static CustomerResponse fromEntity(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhoneNumber()

        );
    }
}
