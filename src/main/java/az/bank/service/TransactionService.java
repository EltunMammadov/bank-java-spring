package az.bank.service;

import az.bank.dto.TransactionDto;
import az.bank.enumm.TransactionType;

import java.math.BigDecimal;

public interface TransactionService {
    void createTransaction(Long accountId, BigDecimal amount, TransactionType transactionType);

    TransactionDto findTransactionByAccountId(Long accountId);

    TransactionDto findTransactionById(Long transactionId);
}
