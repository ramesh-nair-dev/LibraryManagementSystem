package com.example.librarymanagementsystem.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@Entity
public class Reservation extends BaseClass{
    @ManyToOne
    private User user; // who reserved
    @ManyToOne
    private Book book; // reservation is for a book (not specific copy)
    @OneToOne
    private BookItem assignedBookItem; // gets filled when copy becomes available
    private Date reservationDate;       // when reserved
    private Date reservationExpiryDate; // hold time before auto-expire
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;

}
