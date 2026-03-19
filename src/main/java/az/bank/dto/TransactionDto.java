package az.bank.dto;

import az.bank.enumm.TransactionType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TransactionDto {
    Long id;
    BigDecimal amount;
    Date transactionDate;
    TransactionType transactionType;
    AccountDto accountDto;
    BankDto bankDto;
}
