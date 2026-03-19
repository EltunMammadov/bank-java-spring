package az.bank.dto;

import az.bank.enumm.TransactionType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateTransactionDto {
    @NotBlank
    BigDecimal amount;
    @NotNull
    Date transactionDate;
    @NotNull
    TransactionType transactionType;
    @NotNull
    CreateAccountDto createAccountDto;
    @NotNull
    CreateBankDto createBankDto;
}
