package com.example.librarymanagementsystem.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReservationResponseDTO {
    private Long reservationId;
    private String bookTitle;
    private int waitingPosition;
    private String responseMessage;
    private ResponseStatus responseStatus;
}
