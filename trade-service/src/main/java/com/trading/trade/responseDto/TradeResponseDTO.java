package com.trading.trade.responseDto;

import lombok.Data;

@Data
public class TradeResponseDTO {
    private String status;
    private String message;

    public TradeResponseDTO(String status, String message) {
        this.status = status;
        this.message = message;
    }

}