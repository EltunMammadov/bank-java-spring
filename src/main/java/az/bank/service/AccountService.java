package az.bank.service;

import az.bank.dto.AccountDto;
import az.bank.dto.CreateAccountDto;

import java.util.List;

public interface AccountService {
    void createAccount(Long bankId, Long customerId, CreateAccountDto createAccountDto);

    List<AccountDto> findAllAccount();

    AccountDto findAccountById(Long id);

    void updateAccount(Long customerId, CreateAccountDto createAccountDto);

    void deleteAccount(Long id);


}
