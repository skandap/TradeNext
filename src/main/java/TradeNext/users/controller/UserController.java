package TradeNext.users.controller;

import TradeNext.users.dto.UserRequestDto;
import TradeNext.users.dto.UserResponseDto;
import TradeNext.users.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto requestDto) {
        return new ResponseEntity<>(userService.createUser(requestDto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> createUser(@PathVariable Long id) {
        return new ResponseEntity<>(userService.inquireUser(id), HttpStatus.OK);
    }
}
