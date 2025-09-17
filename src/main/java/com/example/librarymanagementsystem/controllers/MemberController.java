package com.example.librarymanagementsystem.controllers;

import com.example.librarymanagementsystem.dtos.*;
import com.example.librarymanagementsystem.models.Book;
import com.example.librarymanagementsystem.models.Reservation;
import com.example.librarymanagementsystem.models.Transactions;
import com.example.librarymanagementsystem.models.User;
import com.example.librarymanagementsystem.services.BookService;
import com.example.librarymanagementsystem.services.ReservationService;
import org.springframework.stereotype.Controller;

@Controller
public class MemberController {

    private final BookService bookService;
    private final ReservationService reservationService;

    public MemberController(
            BookService bookService,
            ReservationService reservationService
    ) {
        this.bookService = bookService;
        this.reservationService = reservationService;
    }

    public BorrowBookResponseDTO borrowBook(
            BorrowBookRequestDTO borrowBookRequestDTO,
            UserMemberDTO userMemberDTO
    ) {
        Book bookFromUser = BorrowBookRequestDTO.toBook(borrowBookRequestDTO);
        User UserFromUser = UserMemberDTO.toUser(userMemberDTO);
        Transactions response = bookService.borrowBook(bookFromUser, UserFromUser);
        return BorrowBookResponseDTO.fromTransaction(response);
    }

    public ReturnResponseDTO returnBook(
            ReturnRequestDTO returnRequestDTO
    ) {
        Transactions transaction = ReturnRequestDTO.toTransactions(returnRequestDTO);
        Transactions transactions = bookService.returnBook(transaction);
        return ReturnResponseDTO.fromTransaction(transactions);
    }

    public ReservationResponseDTO ReserveBook(
            BorrowBookRequestDTO borrowBookRequestDTO,
            UserMemberDTO userMemberDTO
    ){
        Book bookFromUser = BorrowBookRequestDTO.toBook(borrowBookRequestDTO);
        User UserFromUser = UserMemberDTO.toUser(userMemberDTO);
        return reservationService.reserveBook(bookFromUser, UserFromUser);

    }

}
