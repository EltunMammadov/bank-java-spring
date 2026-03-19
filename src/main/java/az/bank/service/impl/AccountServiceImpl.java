package az.bank.service.impl;

import az.bank.dto.AccountDto;
import az.bank.dto.CreateAccountDto;
import az.bank.mapper.AccountMapper;
import az.bank.model.Account;
import az.bank.model.Bank;
import az.bank.model.Customer;
import az.bank.repository.AccountRepository;
import az.bank.repository.BankRepository;
import az.bank.repository.CustomerRepository;
import az.bank.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final CustomerRepository customerRepository;
    private final BankRepository bankRepository;

    @Override
    @Transactional
    public void createAccount(Long bankId,Long customerId,CreateAccountDto createAccountDto) {
        Bank bank = bankRepository.findById(bankId).orElseThrow(RuntimeException::new);
        Customer customer = customerRepository.findById(customerId).orElseThrow(RuntimeException::new);
        Optional<Account> accountNumber = accountRepository.findByAccountNumber(createAccountDto.getAccountNumber());
        if (accountNumber.isPresent()) {
            throw new RuntimeException();
        }
        Account account = accountMapper.dtoToAccount(createAccountDto);
        account.setCustomer(customer);
        account.setBank(bank);
        accountRepository.save(account);
    }

    @Override
    public List<AccountDto> findAllAccount() {
        return accountRepository.findAll().stream().map(accountMapper::accountToDto).toList();
    }

    @Override
    public AccountDto findAccountById(Long id) {
        return accountRepository.findById(id)
                .stream().map(accountMapper::accountToDto).findAny().orElseThrow(RuntimeException::new);
    }

    @Override
    @Transactional
    public void updateAccount(Long customerId, CreateAccountDto createAccountDto) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(RuntimeException::new);
        Account account = accountRepository.findById(customerId).orElseThrow(RuntimeException::new);
        account.setAccountNumber(createAccountDto.getAccountNumber());
        account.setAccountType(createAccountDto.getAccountType());
        account.setBalance(createAccountDto.getBalance());
        account.setCustomer(customer);
        accountRepository.save(account);
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }
}
