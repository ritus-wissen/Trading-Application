package com.trading.trade.controller;

import com.trading.trade.requestDto.TradeRequestDTO;
import com.trading.trade.responseDto.TradeResponseDTO;
import com.trading.trade.service.TradePublisherService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    private final TradePublisherService tradePublisherService;

    public TradeController(TradePublisherService tradePublisherService) {
        this.tradePublisherService = tradePublisherService;
    }

    @PostMapping("/publish")
    public ResponseEntity<TradeResponseDTO> publishTradeMessage(@Valid @RequestBody TradeRequestDTO requestDTO) {
        tradePublisherService.publishTrade(requestDTO);
        TradeResponseDTO response = new TradeResponseDTO(
                "SUCCESS",
                "Trade message published to Kafka successfully."
        );
        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }
}
