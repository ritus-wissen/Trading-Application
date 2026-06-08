package com.trading.trade.models;

import lombok.Data;

@Data
public class EnrichedTradeDTO {
    private String tradeId;
    private String time;
    private Double amount;
    private String accountNumber;
    private String accountHolderName;
    private String currency;
    private String branch;

    public EnrichedTradeDTO(String tradeId, String time, Double amount, String accountNumber,
                            String accountHolderName, String currency, String branch) {
        this.tradeId = tradeId;
        this.time = time;
        this.amount = amount;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.currency = currency;
        this.branch = branch;
    }


}