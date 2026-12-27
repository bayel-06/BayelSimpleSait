package com.example.BayelSimpleSait.service;

import com.example.BayelSimpleSait.dto.UserDto;
import com.example.BayelSimpleSait.model.UserModel;
import com.example.BayelSimpleSait.repository.UserRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService (UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserModel saveUser(UserDto userDto){
        UserModel user = new UserModel();
        user.setUsername(userDto.getUsername());
        user.setSurname(userDto.getSurname());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        return userRepository.save(user);
    }
    @Transactional(readOnly = true)
    public List<UserModel> searchByUsername(String username) {
        String u = username == null ? "" : username.trim();
        return userRepository.findByUsernameContainingIgnoreCase(u);
    }

    @Transactional
    public long deleteUser(String username) {
        String u = username == null ? "" : username.trim();
        if (u.isEmpty()) {
            return 0L;
        }
        return userRepository.deleteByUsername(u);
    }
    @Transactional
    public boolean renameUser(String username, String newSurname) {
        String u = username == null ? "" : username.trim();
        String s = newSurname == null ? "" : newSurname.trim();

        if (u.isEmpty() || s.isEmpty()) {
            return false;
        }

        List<UserModel> users = userRepository.findByUsername(u);
        if (users.isEmpty()) {
            return false;
        }

        for (UserModel user : users) {
            user.setSurname(s);
        }
        return true;
    }
}
