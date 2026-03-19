package az.bank.controller;

import az.bank.dto.TransactionDto;
import az.bank.enumm.TransactionType;
import az.bank.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transaction/v1")
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping
    public void createTransaction(@PathVariable(name = "accountId") Long accountId,
                                  @RequestParam BigDecimal amount,
                                  @RequestParam TransactionType transactionType) {
         transactionService.createTransaction(accountId, amount, transactionType);
    }

    @GetMapping("/account/{accountId}")
    public TransactionDto findTransactionByAccountId(@PathVariable(name = "accountId") Long accountId) {
        return transactionService.findTransactionByAccountId(accountId);
    }

    @GetMapping("/{id}")
    public TransactionDto findTransactionById(@PathVariable(name = "transactionId") Long transactionId) {
        return transactionService.findTransactionById(transactionId);
    }
}
