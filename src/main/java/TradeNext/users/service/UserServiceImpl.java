package TradeNext.users.service;

import TradeNext.users.dto.User;
import TradeNext.users.dto.UserRequestDto;
import TradeNext.users.dto.UserResponseDto;
import TradeNext.users.entity.UserEntity;
import TradeNext.users.mapper.UserMapper;
import TradeNext.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper mapper;

    @Override
    public UserResponseDto<User> createUser(UserRequestDto requestDto) {
        UserEntity user = mapper.mapToUser(requestDto);
        userRepository.save(user);
        return mapper.mapToResponse(user);

    }

    @Override
    public UserResponseDto<User> inquireUser(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Invalid Id passed"));
        return mapper.mapToResponse(user);
    }
}
