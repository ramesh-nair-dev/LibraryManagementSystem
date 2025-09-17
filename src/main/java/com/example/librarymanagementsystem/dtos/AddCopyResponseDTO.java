package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.BookItem;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter

public class AddCopyResponseDTO {
    private Long copyId;
    private String responseMessage;
    private ResponseStatus responseStatus;

    public static AddCopyResponseDTO fromBookItem(BookItem bookItem){
        AddCopyResponseDTO addCopyResponseDTO = new AddCopyResponseDTO();
        addCopyResponseDTO.setCopyId(bookItem.getId());
        addCopyResponseDTO.setResponseMessage("Copy added successfully with ID: " + bookItem.getId());
        addCopyResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return addCopyResponseDTO;
    }

}
