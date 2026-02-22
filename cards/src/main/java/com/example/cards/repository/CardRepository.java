package com.example.cards.repository;

import com.example.cards.Entity.Cards;
import org.springframework.data.repository.CrudRepository;

import javax.smartcardio.Card;
import java.util.Optional;

public interface CardRepository extends CrudRepository<Cards, Long> {
    Optional<Cards> findBymobileNumber(String mobileNumber);
    Optional<Cards> findByCardNumber(String cardNumber);
}
