package az.bank.dto;

import az.bank.enumm.AccountType;
import lombok.*;
import lombok.experimental.FieldDefaults;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountDto {
    Long id;
    String accountNumber;
    AccountType accountType;
    BigDecimal balance;
    CustomerDto customerDto;
    BankDto bankDto;
}
