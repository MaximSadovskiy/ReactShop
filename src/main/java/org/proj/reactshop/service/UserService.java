package org.proj.reactshop.service;

import org.proj.reactshop.model.Users;
import org.proj.reactshop.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public Users registerUser(String username, String email, String password, String fullName) {
        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Имя пользователя не может быть пустым");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email не может быть пустым");
        }
        if (password == null || password.length() < 3) {
            throw new IllegalArgumentException("Пароль должен быть не меньше 3 символов");
        }
        if (userRepository.findByUserName(username).isPresent()) {
            throw new IllegalArgumentException("Пользователь уже существует");
        }
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("На эту почту уже зарегистрирован аккаунт");
        }

        var user = new Users();
        user.setUserName(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setFullName(fullName);

        return userRepository.save(user);
    }
}
