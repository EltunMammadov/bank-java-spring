package az.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateCustomerDto {
    @NotBlank
    @Size(min = 4, max = 30)
    String name;
    @NotBlank
    @Size(min = 4, max = 30)
    String surname;
    @NotBlank
    @Size(min = 15, max = 50)
    String email;
    @NotBlank
    String phoneNumber;
    @NotNull
    CreateBankDto createBankDto;
    @NotNull
    List<CreateAccountDto> createAccountDtos = new ArrayList<>();
}
