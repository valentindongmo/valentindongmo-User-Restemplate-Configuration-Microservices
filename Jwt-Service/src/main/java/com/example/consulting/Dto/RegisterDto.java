package com.example.consulting.Dto;


import com.example.consulting.model.RoleModel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;


import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RegisterDto {
    private int id;
    private String username;
    private String email;
    private String pasword;
    private List<RoleModel> roles;

}
