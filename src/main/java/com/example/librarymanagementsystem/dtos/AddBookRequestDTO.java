package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.BookItem;
import com.example.librarymanagementsystem.models.Book;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
public class AddBookRequestDTO {
    private String title;
    private String author;
    private String publisher;
    private Date publishedDate;
    private List<BookItem> bookItems;

    public static Book toBook(AddBookRequestDTO addBookRequestDTO){
        Book book = new Book();
        book.setTitle(addBookRequestDTO.getTitle());
        book.setAuthor(addBookRequestDTO.getAuthor());
        book.setPublisher(addBookRequestDTO.getPublisher());
        book.setPublishedDate(addBookRequestDTO.getPublishedDate());
        book.setBookItems(addBookRequestDTO.getBookItems());
        return book;
    }
}
