package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.Book;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class AddCopyRequestDTO {
    private Long bookId;
    private String title;
    private String author;
    private Date publishedDate;
    private String publisher;

    public static Book toBook(AddCopyRequestDTO addCopyRequestDTO){
        Book book = new Book();
        book.setId(addCopyRequestDTO.getBookId());
        book.setTitle(addCopyRequestDTO.getTitle());
        book.setAuthor(addCopyRequestDTO.getAuthor());
        book.setPublishedDate(addCopyRequestDTO.getPublishedDate());
        book.setPublisher(addCopyRequestDTO.getPublisher());
        return book;
    }

}
