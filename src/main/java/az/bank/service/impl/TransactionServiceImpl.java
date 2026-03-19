package az.bank.service.impl;

import az.bank.dto.TransactionDto;
import az.bank.enumm.TransactionType;
import az.bank.mapper.TransactionMapper;
import az.bank.model.Account;
import az.bank.model.Transaction;
import az.bank.repository.AccountRepository;
import az.bank.repository.TransactionRepository;
import az.bank.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final AccountRepository accountRepository;

    @Override
    public void createTransaction(Long accountId, BigDecimal amount, TransactionType transactionType) {
        Account account = accountRepository.findById(accountId).orElseThrow(RuntimeException::new);
        if (transactionType == TransactionType.WITHDRAWAL && account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException();
        }

        if (transactionType == TransactionType.DEPOSIT) {
            account.setBalance(account.getBalance().add(amount));
        }
        else {
            account.setBalance(account.getBalance().subtract(amount));
        }

        Transaction transaction = Transaction.builder()
                .account(account)
                .amount(amount)
                .transactionType(transactionType)
                .transactionDate(new Date())
                .build();
        accountRepository.save(account);
        transactionRepository.save(transaction);
    }

    @Override
    public TransactionDto findTransactionByAccountId(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }

    @Override
    public TransactionDto findTransactionById(Long transactionId) {
        return transactionRepository.findById(transactionId)
                .stream().map(transactionMapper::transactionToDto).findAny().orElseThrow(RuntimeException::new);
    }
}
