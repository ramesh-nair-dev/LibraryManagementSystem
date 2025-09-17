package com.example.librarymanagementsystem.repository;

import com.example.librarymanagementsystem.models.Book;
import com.example.librarymanagementsystem.models.Reservation;
import com.example.librarymanagementsystem.models.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    int countByBookAndStatusAndReservationDateBefore(
            Book book,
            ReservationStatus reservationStatus,
            Date reservationDate
    );

    Optional<Reservation> findFirstByBookAndStatusOrderByReservationDateAsc(
            Book book,
            ReservationStatus reservationStatus
    );

}
