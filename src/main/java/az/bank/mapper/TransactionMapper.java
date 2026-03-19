package az.bank.mapper;

import az.bank.dto.AccountDto;
import az.bank.dto.CreateAccountDto;
import az.bank.dto.CreateTransactionDto;
import az.bank.dto.TransactionDto;
import az.bank.model.Account;
import az.bank.model.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TransactionMapper {
    Transaction dtoToTransaction(CreateTransactionDto createTransactionDto);

    TransactionDto transactionToDto(Transaction transaction);
}
