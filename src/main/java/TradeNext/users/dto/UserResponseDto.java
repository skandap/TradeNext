package TradeNext.users.dto;


import lombok.Builder;

@Builder
public record UserResponseDto<T>(

        Boolean success,

        String status,

        String message,

        T data
) {
}
