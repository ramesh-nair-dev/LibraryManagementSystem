package com.example.librarymanagementsystem.dtos;


import com.example.librarymanagementsystem.models.Book;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddBookResponseDTO {
    private Long id;
    private String responseMessage;
    private ResponseStatus responseStatus;

    public static AddBookResponseDTO fromBooks(Book book){
        AddBookResponseDTO addBookResponseDTO = new AddBookResponseDTO();
        addBookResponseDTO.setId(book.getId());
        addBookResponseDTO.setResponseMessage("Book added successfully with ID: " + book.getId());
        addBookResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return addBookResponseDTO;
    }

}
