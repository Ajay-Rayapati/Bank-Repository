package com.example.cards.mapper;

import com.example.cards.Entity.Cards;
import com.example.cards.dto.CardDto;

import javax.smartcardio.Card;

public class CardMapper {

    public static CardDto mapCardToCatdDto(Cards card, CardDto carddto) {;
        carddto.setMobileNumber(card.getMobileNumber());
        carddto.setCardType(card.getCardType());
        carddto.setTotalLimit(card.getTotalLimit());
        carddto.setAvailableAmount(card.getAvailableAmount());
        carddto.setAmountUsed(card.getAmountUsed());
        carddto.setCardNumber(String.valueOf(card.getCardNumber()));

        return carddto;
    }

}
