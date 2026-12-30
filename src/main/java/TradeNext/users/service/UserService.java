package TradeNext.users.service;

import TradeNext.users.dto.User;
import TradeNext.users.dto.UserRequestDto;
import TradeNext.users.dto.UserResponseDto;

public interface UserService {

    UserResponseDto<User> createUser(UserRequestDto requestDto);

    UserResponseDto<User> inquireUser(Long id);


}
