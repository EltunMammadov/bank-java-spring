package az.bank.repository;

import az.bank.dto.TransactionDto;
import az.bank.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    TransactionDto findByAccountId(Long accountId);

}
