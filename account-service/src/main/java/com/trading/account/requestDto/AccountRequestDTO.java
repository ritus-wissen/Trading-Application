package com.trading.account.requestDto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotBlank(message = "Account number cannot be empty")
    @Size(min = 5, max = 20, message = "Account number must be between 5 and 20 characters")
    private String accountNumber;

    @NotBlank(message = "Account holder name cannot be empty")
    private String accountHolderName;

    @NotBlank(message = "Currency cannot be empty")
    @Size(min = 3, max = 3, message = "Currency must be a 3-letter code (e.g., USD, INR)")
    private String currency;

    @NotBlank(message = "Branch cannot be empty")
    private String branch;

}
