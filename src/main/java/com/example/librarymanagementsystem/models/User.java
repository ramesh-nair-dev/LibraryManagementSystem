package com.example.librarymanagementsystem.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class User extends BaseClass {
    private String name;
    private String email;
    private String phoneNumber;
    private String address;
    private UserType userType;
    private int borrowLimit;
    @OneToMany(mappedBy = "user")
    private List<Transactions> transactionsList;
}
