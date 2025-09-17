package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.User;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserMemberDTO {
    private Long id;
    private String name;
    private int borrowLimit;

    public static User toUser(UserMemberDTO userMemberDTO){
        User user = new User();
        user.setId(userMemberDTO.getId());
        user.setName(userMemberDTO.getName());
        user.setBorrowLimit(userMemberDTO.getBorrowLimit());
        return user;
    }
}
