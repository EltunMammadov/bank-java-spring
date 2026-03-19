package az.bank.dto;

import az.bank.enumm.AccountType;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class CreateAccountDto {
    @NotBlank
    String accountNumber;
    @NotNull
    @Enumerated(EnumType.STRING)
    AccountType accountType;
    @NotNull
    BigDecimal balance;
    @NotNull
    CreateCustomerDto createCustomerDto;
    @NotNull
    CreateBankDto bankDto;
}
