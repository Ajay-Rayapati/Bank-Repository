package com.example.cards.controller;

import com.example.cards.Exceptions.ResourceNotFoundException;
import com.example.cards.constants.CardConstants;
import com.example.cards.dto.CardDto;
import com.example.cards.dto.ResponseDto;
import com.example.cards.service.ICardService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/card")
@AllArgsConstructor
@Validated
public class CardController {
    private ICardService cardService;

    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createCard(@Valid @RequestParam
                                                  @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                  String mobileNumber){
        cardService.createCard(mobileNumber);
        return ResponseEntity.status(HttpStatus.CREATED).
                body(new ResponseDto(CardConstants.STATUS_201, CardConstants.MESSAGE_201));
    }

    @GetMapping("/fetch")
    public ResponseEntity<CardDto> fetchCardDetails(@RequestParam
                                                    @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                    String mobileNumber){
       CardDto carddetails= cardService.fetchCarddetails(mobileNumber);
       if(carddetails!=null){
           return ResponseEntity.status(HttpStatus.OK).body(carddetails);
       }
       else{
           throw new ResourceNotFoundException("CardDetails","Mobile number",mobileNumber);
       }
    }

    @PutMapping("/updatecard")
    public ResponseEntity<ResponseDto> updateCard(@Valid @RequestBody CardDto cardDetails){
        cardService.updateCard(cardDetails);
        return  ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(CardConstants.STATUS_200,CardConstants.MESSAGE_200));
    }

    @DeleteMapping("/deletecard")
    public ResponseEntity<ResponseDto> deleteCard(@RequestParam
                                                      @Pattern(regexp="(^$|[0-9]{10})",message = "Mobile number must be 10 digits")
                                                      String mobileNumber){
        cardService.deletecard(mobileNumber);
        return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(CardConstants.STATUS_200,CardConstants.MESSAGE_200));
    }
}
