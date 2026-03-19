package az.bank.mapper;

import az.bank.dto.CreateTransactionDto;
import az.bank.dto.TransactionDto;
import az.bank.dto.TransactionDto.TransactionDtoBuilder;
import az.bank.model.Transaction;
import az.bank.model.Transaction.TransactionBuilder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T14:16:09+0400",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 20.0.2.1 (Amazon.com Inc.)"
)
@Component
public class TransactionMapperImpl implements TransactionMapper {

    @Override
    public Transaction dtoToTransaction(CreateTransactionDto createTransactionDto) {
        if ( createTransactionDto == null ) {
            return null;
        }

        TransactionBuilder transaction = Transaction.builder();

        transaction.amount( createTransactionDto.getAmount() );
        transaction.transactionDate( createTransactionDto.getTransactionDate() );
        transaction.transactionType( createTransactionDto.getTransactionType() );

        return transaction.build();
    }

    @Override
    public TransactionDto transactionToDto(Transaction transaction) {
        if ( transaction == null ) {
            return null;
        }

        TransactionDtoBuilder transactionDto = TransactionDto.builder();

        transactionDto.id( transaction.getId() );
        transactionDto.amount( transaction.getAmount() );
        transactionDto.transactionDate( transaction.getTransactionDate() );
        transactionDto.transactionType( transaction.getTransactionType() );

        return transactionDto.build();
    }
}
