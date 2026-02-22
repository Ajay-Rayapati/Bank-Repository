package com.example.cards.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.aspectj.bridge.Message;

@Data
public class CardDto {

    @NotEmpty(message = "Mobile number can not be null or empty")
    @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile Number must be 10 digits")
    private String mobileNumber;

    @NotEmpty(message = "Card number can not be null or empty")
    @Pattern(regexp="(^$|[0-9]{12})",message = "CardNumber must be 12 digits")
    private String cardNumber;

    @NotEmpty(message = "Card Type number can not be null or empty")
    private String cardType;

    @Positive(message = "Total limit greater than zero")
    private int totalLimit;

    @PositiveOrZero(message = "Amountused greater than or equals to zero")
    private int amountUsed;

    @PositiveOrZero(message = "Amountused greater than or equals to zero")
    private int availableAmount;
}
