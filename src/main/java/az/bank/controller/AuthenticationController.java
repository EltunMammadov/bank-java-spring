package az.bank.controller;

import az.bank.dto.authDto.LoginUserDto;
import az.bank.dto.authDto.RegisterUserDto;
import az.bank.dto.authDto.TokenResponseDto;
import az.bank.security.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthenticationController {
    private final UserService service;


    @PostMapping("/register")
    public void register(@RequestBody RegisterUserDto dto) {
        service.register(dto);
    }

    @PostMapping("/login")
    public TokenResponseDto login(@RequestBody LoginUserDto dto) {
        return service.login(dto);
    }
}
