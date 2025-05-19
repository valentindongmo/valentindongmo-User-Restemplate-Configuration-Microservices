package com.example.consulting.services.implservice;


import com.example.consulting.Dto.LoginUserDto;
import com.example.consulting.Dto.RegisterDto;
import com.example.consulting.Dto.UserDto;
import com.example.consulting.config.ModelMappers;
import com.example.consulting.exeption.UserNotFoundException;
import com.example.consulting.model.RoleModel;
import com.example.consulting.model.UserModel;
import com.example.consulting.repository.RoleRepository;
import com.example.consulting.repository.UserRepository;
import com.example.consulting.services.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class UserServiveImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ModelMappers modelMappers;

    private final AuthenticationManager authenticationManager;

    @Autowired
    private final PasswordEncoder passwordEncoder;

    public UserServiveImpl(AuthenticationManager authenticationManager,PasswordEncoder passwordEncoder,ModelMappers modelMappers,RoleRepository roleRepository,UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.modelMappers = modelMappers;
        this.roleRepository = roleRepository;
        this.userRepository = userRepository;
    }
    @Override
    public UserDto saveUser(RegisterDto userModel) {
        log.info("add user");
        try {
            UserModel u = modelMappers.modelMapper().map(userModel,UserModel.class);
            List<RoleModel> roles=userModel.getRoles();
            List<RoleModel> roleModels=new ArrayList<>();
            for (RoleModel r : roles){
                int idRole= r.getId_role();
               Optional<RoleModel> role=roleRepository.findById(idRole);
               if (!role.isPresent()){
                   r = roleRepository.save(r);
               }
               roleModels.add(r);
            }
            userModel.setRoles(roleModels);
            String password;

            if (u.getPassword() == null) {
                password = passwordEncoder.encode("pacom");
            } else {
                password = passwordEncoder.encode(userModel.getPasword());
            }
            u.setPassword(password);
            u =this.userRepository.save(u);
            return modelMappers.modelMapper().map(u, UserDto.class);
        } catch (Exception e) {
            log.error("not add user");
            throw new RuntimeException(e.getMessage());
        }

    }
    @Override
    public List<UserDto> getUsers() {
        log.info("list user");
        try {
            List<UserModel> users=this.userRepository.findAll();
            List<UserDto> userDtos = new ArrayList<>();
            for (UserModel u : users) {
                UserDto userDto = modelMappers.modelMapper().map(u, UserDto.class);
                userDtos.add(userDto);
            }
            return userDtos;
        } catch (RuntimeException e) {
            log.error("not list user");
            throw new RuntimeException(e.getMessage());
        }
    }
    @Override
    public UserDto updateUser(int id, RegisterDto userModel) {
        log.info("update user {}",id);
        Optional<UserModel> foundUser = this.userRepository.findById(id);
        if (id == userModel.getId() && foundUser.isPresent()) {
            UserModel u = modelMappers.modelMapper().map(userModel, UserModel.class);
            return modelMappers.modelMapper().map(u, UserDto.class);
        }
        log.error("NotFound update user");
        throw new UserNotFoundException(id);
    }

    @Override
    public Boolean deleteUser(int id) {
        log.info("delete user");
        Optional<UserModel> foundUser = this.userRepository.findById(id);
        if (foundUser.isPresent()) {
            UserModel userModel = foundUser.get();
            this.userRepository.delete(userModel);
        }
        log.error("not found delete");
        throw new UserNotFoundException(id);
    }

    @Override
    public UserDto getUserById(final Integer id) {
        log.info(" Get user by id ");
        Optional<UserModel> u = userRepository.findById(id);
        if (u.isPresent()){
            return modelMappers.modelMapper().map(u, UserDto.class);
        }
        throw new UserNotFoundException(id);
    }


    // nous ajoutons uniquement la methode si
    @Override
    public UserModel authentificate(LoginUserDto userDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userDto.getEmail(),
                        userDto.getPassword()
                )
        );

        UserModel u =userRepository.findByEmail(userDto.getEmail())
                .orElseThrow();
        return u;
    }
}
