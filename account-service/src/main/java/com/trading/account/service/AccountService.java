package com.trading.account.service;

import com.trading.account.entity.Account;
import com.trading.account.repository.AccountRepository;
import com.trading.account.requestDto.AccountRequestDTO;
import com.trading.account.responseDto.AccountResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponseDTO createAccount(AccountRequestDTO requestDTO,String customerName) {
        Account account = new Account(
                requestDTO.getAccountNumber(),
                requestDTO.getAccountHolderName(),
                requestDTO.getCurrency(),
                requestDTO.getBranch()
        );
        Account savedAccount = accountRepository.save(account);

        return mapToResponseDTO(savedAccount);
    }

    public Optional<AccountResponseDTO> getAccountDetails(String accountNumber) {
        return accountRepository.findById(accountNumber)
                .map(this::mapToResponseDTO);
    }

    public List<AccountResponseDTO> getAllAccounts() {
        return accountRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private AccountResponseDTO mapToResponseDTO(Account account) {
        return new AccountResponseDTO(
                account.getAccountNumber(),
                account.getAccountHolderName(),
                account.getCurrency(),
                account.getBranch()
        );
    }
}
