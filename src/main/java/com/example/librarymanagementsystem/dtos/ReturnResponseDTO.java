package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.Transactions;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReturnResponseDTO {
    private String responseMessage;
    private ResponseStatus status;

    public static ReturnResponseDTO fromTransaction(Transactions transaction) {
        ReturnResponseDTO returnResponseDTO = new ReturnResponseDTO();
        returnResponseDTO.setResponseMessage("Book returned successfully with Transaction ID: " + transaction.getId());
        returnResponseDTO.setStatus(ResponseStatus.SUCCESS);
        return returnResponseDTO;
    }
}
