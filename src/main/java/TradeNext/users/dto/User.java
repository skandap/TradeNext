package TradeNext.users.dto;

import lombok.Builder;

@Builder
public record User(
        String email,
        String phoneNumber,
        String UserName
) {
}
