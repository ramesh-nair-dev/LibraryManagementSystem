package com.example.librarymanagementsystem.controllers;

import com.example.librarymanagementsystem.dtos.*;
import com.example.librarymanagementsystem.models.Book;
import com.example.librarymanagementsystem.models.BookItem;
import com.example.librarymanagementsystem.models.UserType;
import com.example.librarymanagementsystem.services.BookService;
import org.springframework.stereotype.Controller;

@Controller
public class AdminController {
    private final BookService bookService;

    public AdminController(
            BookService bookService
    ) {
        this.bookService = bookService;
    }

    public AddBookResponseDTO addBook(
            AddBookRequestDTO addBookRequestDTO,
            UserDTO userDTO
    ){
        if(userDTO.getUserType() != UserType.ADMIN){
            throw new RuntimeException("Only admin can add book");
        }
        Book savedBook = bookService.addBook(AddBookRequestDTO.toBook(addBookRequestDTO));
        bookService.addCopy(savedBook);
        return AddBookResponseDTO.fromBooks(savedBook);

    }

    public AddCopyResponseDTO addCopy (
            AddCopyRequestDTO addCopyRequestDTO,
            UserDTO userDTO

    ){
        if(userDTO.getUserType() != UserType.ADMIN){
            throw new RuntimeException("Only admin can add copy");
        }
        Book book = AddCopyRequestDTO.toBook(addCopyRequestDTO);
        BookItem savedCopy = bookService.addCopy(book);
        return AddCopyResponseDTO.fromBookItem(savedCopy);

    }

    }

