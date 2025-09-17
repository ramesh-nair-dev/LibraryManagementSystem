package com.example.librarymanagementsystem.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class BookItem extends BaseClass {
    @ManyToOne
    private Book book;
    private BookStatus status;
    private String rackLocation;
}
