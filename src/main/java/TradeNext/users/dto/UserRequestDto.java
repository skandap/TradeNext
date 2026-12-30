package TradeNext.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record UserRequestDto(

        @Email(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$", message = "Invalid email format")
        @NotBlank(message = "Email is mandatory")
        String email,

        @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid format")
        @NotBlank(message = "Phone number is mandatoy")
        String phoneNumber,

        @NotBlank(message = "User name is mandatory")
        String UserName
) {


}
