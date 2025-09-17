package com.example.librarymanagementsystem.dtos;

import com.example.librarymanagementsystem.models.Transactions;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReturnRequestDTO {
    private Long transactionId;

    public static Transactions toTransactions(ReturnRequestDTO returnRequestDTO) {
        Transactions transactions = new Transactions();
        transactions.setId(returnRequestDTO.getTransactionId());
        return transactions;
    }
}
