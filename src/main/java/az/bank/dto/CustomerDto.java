package az.bank.dto;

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
public class CustomerDto {
    Long id;
    String name;
    String surname;
    String email;
    String phoneNumber;
    BankDto bankDto;
    List<AccountDto> accountDtos = new ArrayList<>();

}
