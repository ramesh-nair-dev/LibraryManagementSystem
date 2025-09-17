package com.example.librarymanagementsystem.services;

import com.example.librarymanagementsystem.models.*;
import com.example.librarymanagementsystem.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Service
public class BookService {
    private final BooksRepository booksRepository;
    private final BookItemRepository bookItemRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final ReservationRepository reservationRepository;

    public BookService(
            BooksRepository booksRepository,
            BookItemRepository bookItemRepository,
            TransactionRepository transactionRepository,
            UserRepository userRepository,
            ReservationRepository reservationRepository
    ) {
        this.booksRepository = booksRepository;
        this.bookItemRepository = bookItemRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.reservationRepository = reservationRepository;
    }

    public Book addBook(
            Book book
    ) {
        return booksRepository.save(book);
    }

    public BookItem addCopy(Book book){
        Book existingBook = booksRepository.findById(book.getId()).orElseGet(()-> booksRepository.save(book));
        BookItem bookItem = new BookItem();
        bookItem.setBook(existingBook);
        bookItem.setStatus(BookStatus.AVAILABLE);
        return bookItemRepository.save(bookItem);
    }

    @Transactional
    public Transactions borrowBook(
            Book book,
            User user)
    {

        Optional<Book> existingBook = booksRepository.findById(book.getId());
        if(existingBook.isEmpty()){
            throw new RuntimeException("Book not found");
        }

        Optional<User> userOptional = userRepository.findById(user.getId());
        if(userOptional.isEmpty()){
            throw new RuntimeException("User not found");
        }

        User existingUser = userOptional.get();
        List<Transactions> existingUserTransactionsList = existingUser.getTransactionsList();

        boolean hasUnpaidFines = existingUserTransactionsList.stream()
                .anyMatch(
                        t -> t.getFineAmount() > 0
                                && t.getStatus() == TransactionStatus.RETURNED
                                && t.getFineStatus() == FineStatus.UNPAID
                );

        if(hasUnpaidFines){
            throw new RuntimeException("User has unpaid fines");
        }

        Optional<Reservation> firstReservation = reservationRepository
                .findFirstByBookAndStatusOrderByReservationDateAsc(existingBook.get(), ReservationStatus.RESERVED);

        if(firstReservation.isPresent()) {
            if(!firstReservation.get().getUser().getId().equals(existingUser.getId())) {
                throw new RuntimeException("Book is reserved by another user");
            } else {
                // Mark reservation fulfilled for this user
                Reservation reservation = firstReservation.get();
                reservation.setStatus(ReservationStatus.FULFILLED);
                reservationRepository.save(reservation);
            }
        }



        long activeBorrowCount = existingUserTransactionsList.stream()
                .filter(t -> t.getStatus() == TransactionStatus.BORROWED)
                .count();

        if(activeBorrowCount >= existingUser.getBorrowLimit()){
            throw new RuntimeException("Borrow limit exceeded");
        }


        Book savedBook = existingBook.get();
        BookItem bookItem = savedBook.getBookItems().stream()
                .filter(b->b.getStatus().equals(BookStatus.AVAILABLE))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No copies available"));

        bookItem.setStatus(BookStatus.ISSUED);
        BookItem issuedBook = bookItemRepository.save(bookItem);

        // You can also create a transaction record here to keep track of the borrowing

        Transactions transactions = new Transactions();
        transactions.setBookItems(issuedBook);
        transactions.setUser(existingUser);
        transactions.setIssueDate(new Date());
        transactions.setDueDate(getDueDate()); // Due in 15 days
        transactions.setStatus(TransactionStatus.BORROWED);
        Transactions response = transactionRepository.save(transactions);

        existingUserTransactionsList.add(transactions);
        userRepository.save(existingUser);


        return response;


    }

    private Date getDueDate() {
        return new Date(System.currentTimeMillis() + 15* 24 * 60 * 60 * 1000);
    }

    public Transactions returnBook(
            Transactions transactions
    ){
        Optional<Transactions> existingTransaction = transactionRepository.findById(transactions.getId());
        if(existingTransaction.isEmpty()) {
            throw new RuntimeException("Transaction not found");
        }

        Transactions savedTransaction = existingTransaction.get();
        if(savedTransaction.getStatus() != TransactionStatus.BORROWED) {
            throw new RuntimeException("Book is not borrowed");
        }

        Date currentDate = new Date();
        if(currentDate.after(savedTransaction.getDueDate())){
            long diffMs = currentDate.getTime() - savedTransaction.getDueDate().getTime();
            long daysLate = TimeUnit.DAYS.convert(diffMs, TimeUnit.MILLISECONDS);
            double fineAmount = daysLate * 5.0; // Assuming $5 per day late
            savedTransaction.setFineAmount(fineAmount);
        }

        Optional<Reservation> nextReservation = reservationRepository
                .findFirstByBookAndStatusOrderByReservationDateAsc(savedTransaction.getBookItems().getBook(), ReservationStatus.PENDING);


        if(nextReservation.isPresent()){
            BookItem bookItem = savedTransaction.getBookItems();
            Reservation reservation = nextReservation.get();
            bookItem.setStatus(BookStatus.RESERVED);
            bookItemRepository.save(bookItem);
            reservation.setStatus(ReservationStatus.RESERVED);
            reservationRepository.save(reservation);
            // Notify the user - For simplicity, we'll just print a message here
            System.out.println("Notifying user " + reservation.getUser().getName() + " that the book " + reservation.getBook().getTitle() + " is now available for pickup.");
        }
        else{
            BookItem bookItem = savedTransaction.getBookItems();
            bookItem.setStatus(BookStatus.AVAILABLE);
            bookItemRepository.save(bookItem);
        }



        savedTransaction.setReturnDate(new Date());
        savedTransaction.setStatus(TransactionStatus.RETURNED);
        return transactionRepository.save(savedTransaction);


    }


}
