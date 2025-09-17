package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.Book;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;


@Getter
@Setter
public class BorrowBookRequestDTO {
    private String title;
    private String author;
    private String publisher;
    private Date publishedDate;

    public static Book toBook(BorrowBookRequestDTO borrowBookRequestDTO){
        Book book = new Book();
        book.setTitle(borrowBookRequestDTO.getTitle());
        book.setAuthor(borrowBookRequestDTO.getAuthor());
        book.setPublisher(borrowBookRequestDTO.getPublisher());
        book.setPublishedDate(borrowBookRequestDTO.getPublishedDate());
        return book;
    }
}
