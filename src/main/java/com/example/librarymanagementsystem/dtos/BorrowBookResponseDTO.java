package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.Transactions;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BorrowBookResponseDTO {
    private String responseMessage;
    private ResponseStatus responseStatus;

    public static BorrowBookResponseDTO fromTransaction(Transactions transaction) {
        BorrowBookResponseDTO borrowBookResponseDTO = new BorrowBookResponseDTO();
        borrowBookResponseDTO.setResponseMessage("Book borrowed successfully : "+transaction.getBookItems().getBook().getTitle() + " issued by " + transaction.getUser().getName() + " on " + transaction.getIssueDate());
        borrowBookResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        return borrowBookResponseDTO;
    }
}
