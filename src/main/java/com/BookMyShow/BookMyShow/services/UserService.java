package com.BookMyShow.BookMyShow.services;

import com.BookMyShow.BookMyShow.dto.UserDto;
import com.BookMyShow.BookMyShow.exception.ResourceNotFoundException;
import com.BookMyShow.BookMyShow.model.User;
import com.BookMyShow.BookMyShow.respository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDto createUser(UserDto userDto) {
        User user = maptoEntity(userDto);
        User savedUser = userRepository.save(user);;
        return mapToDto(savedUser);

    }

    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id).
                orElseThrow(() -> new ResourceNotFoundException("User nnot found with id :" + id));
        return mapToDto(user);
    }

    public List<UserDto> getAllUser() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this :: mapToDto)
                .collect(Collectors.toList());
    }

    // update user

    // delete user

    private UserDto mapToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPhoneNumber(user.getPhoneNumber());
        return userDto;
    }
    private User  maptoEntity(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhoneNumber());

        return user;
    }
}
