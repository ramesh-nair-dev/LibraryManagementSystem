package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.UserType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDTO {
    private String name;
    private UserType userType;
}
