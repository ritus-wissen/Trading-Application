package com.trading.account.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountResponseDTO {

    private String accountNumber;
    private String accountHolderName;
    private String currency;
    private String branch;

}
