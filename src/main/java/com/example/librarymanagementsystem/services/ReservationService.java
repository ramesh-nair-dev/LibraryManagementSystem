package com.example.librarymanagementsystem.services;

import com.example.librarymanagementsystem.dtos.ReservationResponseDTO;
import com.example.librarymanagementsystem.dtos.ResponseStatus;
import com.example.librarymanagementsystem.models.*;
import com.example.librarymanagementsystem.repository.BooksRepository;
import com.example.librarymanagementsystem.repository.ReservationRepository;
import com.example.librarymanagementsystem.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final BooksRepository booksRepository;

    public ReservationService(
            ReservationRepository reservationRepository,
            UserRepository userRepository,
            BooksRepository booksRepository
    ) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.booksRepository = booksRepository;
    }

    @Transactional
    public ReservationResponseDTO reserveBook(
            Book book,
            User user){

        Optional<Book> existingBook = booksRepository.findById(book.getId());
        if(existingBook.isEmpty()){
            throw new RuntimeException("Book with id " + book.getId() + " not found");
        }
        Optional<User> userOptional = userRepository.findById(user.getId());
        if(userOptional.isEmpty()){
            throw new RuntimeException("User with id " + user.getId() + " not found");
        }

        boolean available = existingBook.get().getBookItems().stream()
                .anyMatch(b -> b.getStatus() == BookStatus.AVAILABLE);

        if (available) {
            throw new RuntimeException("Book with id " + book.getId() + " is available. No need to reserve.");
        }


        Reservation reservation = new Reservation();
        reservation.setBook(existingBook.get());
        reservation.setUser(userOptional.get());
        reservation.setStatus(ReservationStatus.PENDING);
        reservation.setReservationDate(new Date());
        Reservation response = reservationRepository.save(reservation);

        int waitlistPosition = reservationRepository
                .countByBookAndStatusAndReservationDateBefore(
                        reservation.getBook(),
                        ReservationStatus.PENDING,
                        reservation.getReservationDate()
                )+1;

        ReservationResponseDTO reservationResponseDTO = new ReservationResponseDTO();
        reservationResponseDTO.setReservationId(response.getId());
        reservationResponseDTO.setBookTitle(response.getBook().getTitle());
        reservationResponseDTO.setWaitingPosition(waitlistPosition);
        reservationResponseDTO.setResponseStatus(ResponseStatus.SUCCESS);
        reservationResponseDTO.setResponseMessage("Book reserved successfully with ID: " + response.getId());

        return reservationResponseDTO;


    }

}
