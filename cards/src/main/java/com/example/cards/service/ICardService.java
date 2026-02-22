package com.example.cards.service;

import com.example.cards.dto.CardDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;

public interface ICardService {
    void createCard(String mobileNumber);

    CardDto fetchCarddetails(@Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits") String mobileNumber);

    void updateCard(@Valid CardDto cardDetails);

    void deletecard(String mobileNumber);
}
