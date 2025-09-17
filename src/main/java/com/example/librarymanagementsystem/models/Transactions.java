package com.example.librarymanagementsystem.models;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Transactions extends BaseClass {
    @ManyToOne
    private User user;
    @OneToOne
    private BookItem bookItems;
    private Date issueDate;
    private Date dueDate;
    private Date returnDate;
    private double fineAmount;
    private FineStatus fineStatus;
    private TransactionStatus status;
}
