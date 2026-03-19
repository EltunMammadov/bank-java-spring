package az.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateBankDto {
    @NotBlank
    String bankName;
    @NotNull
    List<CreateAccountDto> createAccountDtos;
    @NotNull
    List<CreateCustomerDto> createCustomerDtos;
    @NotNull
    List<CreateTransactionDto> createTransactionDtos;
}
