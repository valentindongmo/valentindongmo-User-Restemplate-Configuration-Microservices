package com.example.consulting.services;


import com.example.consulting.Dto.LoginUserDto;
import com.example.consulting.Dto.RegisterDto;
import com.example.consulting.Dto.UserDto;
import com.example.consulting.model.UserModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    public UserDto saveUser(RegisterDto userModel);

    public List<UserDto> getUsers();

    public UserDto updateUser(int id, RegisterDto userModel);

    public Boolean deleteUser(int id);

    UserDto getUserById(final Integer id);

    public UserModel authentificate(LoginUserDto userDto);
}
