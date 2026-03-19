package az.bank.security;

import az.bank.dto.authDto.LoginUserDto;
import az.bank.dto.authDto.RegisterUserDto;
import az.bank.dto.authDto.TokenResponseDto;
import az.bank.enumm.Role;
import az.bank.exception.BadRequestException;
import az.bank.model.Authority;
import az.bank.model.User;
import az.bank.repository.AuthorityRepository;
import az.bank.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static az.bank.exception.ErrorCodes.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final BCryptPasswordEncoder encoder;
    private final JwtService service;


    public void register(RegisterUserDto dto) {
        Optional<User> byUsername = userRepository.findByUsername(dto.getUsername());
        if (byUsername.isPresent()) {
            throw new BadRequestException(USERNAME_ALREADY_REGISTER);
        } else {
            Authority byRole = authorityRepository.findByRole(Role.USER);
            User user = User.builder()
                    .username(dto.getUsername())
                    .password(encoder.encode(dto.getPassword()))
                    .email(dto.getEmail())
                    .authorities(List.of(byRole))
                    .build();
            userRepository.save(user);
        }
    }

    public TokenResponseDto login(LoginUserDto dto) {
        User user = userRepository.findByUsername(dto.getUsername())
                .orElseThrow(() -> new BadRequestException(USERNAME_NOT_FOUND));
        if (encoder.matches(dto.getPassword(), user.getPassword())) {
            return service.generateToken(user);
        } else {
            throw new BadRequestException(PASSWORD_MISMATCH);
        }
    }
}
