package com.example.demo.users;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public Long createUser(UserCreateDTO data){
        User newUser = new User();

        newUser.setPhoneNumber(data.getPhoneNumber());
        newUser.setFirstName(data.getFirstName());
        newUser.setLastName(data.getLastName());
        newUser.setEmail(data.getEmail());

        String hashedPassword = passwordEncoder.encode(data.getPassword());
        newUser.setPassword(hashedPassword);

        newUser.setRoleEnum(RoleEnum.CUSTOMER);
        newUser.setCreatedAt(LocalDateTime.now());

        newUser.setIsActive(true);

        userRepository.save(newUser);
        return newUser.getId();

    }
}
