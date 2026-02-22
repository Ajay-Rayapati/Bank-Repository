package com.example.cards.service.Impl;

import com.example.cards.Entity.Cards;
import com.example.cards.Exceptions.CardAlreadyExistsException;
import com.example.cards.Exceptions.ResourceNotFoundException;
import com.example.cards.constants.CardConstants;
import com.example.cards.dto.CardDto;
import com.example.cards.mapper.CardMapper;
import com.example.cards.repository.CardRepository;
import com.example.cards.service.ICardService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class Cardservice implements ICardService {
    private CardRepository cardRepository;

    @Override
    public void createCard(String mobileNumber) {
        Optional<Cards> card = cardRepository.findBymobileNumber(mobileNumber);
        if (card.isPresent()) {
            throw new CardAlreadyExistsException("Card already exists with mobile number" + mobileNumber);
        }
        cardRepository.save(createNewCard(mobileNumber));
    }


    private Cards createNewCard(String mobileNumber) {
        Cards card = new Cards();
        card.setMobileNumber(mobileNumber);
        long randomCardNumber = 100000000000L + new Random().nextInt(900000000);
        card.setCardNumber(Long.toString(randomCardNumber));
        card.setCardType(CardConstants.CREDIT_CARD);
        card.setAmountUsed(0);
        card.setAvailableAmount(CardConstants.NEW_CARD_LIMIT);
        card.setTotalLimit(CardConstants.NEW_CARD_LIMIT);
        return card;

    }
    @Override
    public CardDto fetchCarddetails(String mobileNumber) {
        Optional<Cards> card=cardRepository.findBymobileNumber(mobileNumber);
        if (card.isPresent()) {
            return  CardMapper.mapCardToCatdDto(card.get(),new CardDto());
        }
        return null;
    }

    @Override
    public void updateCard(CardDto card) {
        Cards carddto = cardRepository.findByCardNumber(card.getCardNumber())
                .orElseThrow(() -> new ResourceNotFoundException("Card", "CardNumber", card.getCardNumber()));
        carddto.setMobileNumber(card.getMobileNumber());
        carddto.setCardType(card.getCardType());
        carddto.setTotalLimit(card.getTotalLimit());
        carddto.setAvailableAmount(card.getAvailableAmount());
        carddto.setAmountUsed(card.getAmountUsed());
        carddto.setCardNumber(String.valueOf(card.getCardNumber()));
        cardRepository.save(carddto);
    }

    @Override
    public void deletecard(String mobileNumber) {
        Optional<Cards> card = Optional.ofNullable(cardRepository.findBymobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "MobileNumber", mobileNumber)));
        cardRepository.deleteById(card.get().getCardId());

    }


}
