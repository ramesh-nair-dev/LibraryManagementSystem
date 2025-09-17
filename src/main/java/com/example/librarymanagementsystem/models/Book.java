package com.example.librarymanagementsystem.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Book extends BaseClass {
    private String title;
    private String author;
    private String publisher;
    private Date publishedDate;
    @OneToMany(mappedBy = "book")
    private List<BookItem> bookItems;
}
