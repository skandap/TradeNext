package TradeNext.users.mapper;

import TradeNext.users.dto.User;
import TradeNext.users.dto.UserRequestDto;
import TradeNext.users.dto.UserResponseDto;
import TradeNext.users.entity.UserEntity;

public class UserMapper {

    public UserEntity mapToUser(UserRequestDto requestDto) {
        return UserEntity.builder()
                .userName(requestDto.UserName())
                .email(requestDto.email())
                .phoneNumber(requestDto.phoneNumber())
                .build();
    }


    public UserResponseDto mapToResponse(UserEntity entity) {
        User user = User.builder()
                .email(entity.getEmail())
                .UserName(entity.getUserName())
                .phoneNumber(entity.getPhoneNumber())
                .build();

        return UserResponseDto.builder()
                .status("SUCESS")
                .message("CREATED SUCESSFULLY")
                .success(true)
                .data(user)
                .build();

    }
}
