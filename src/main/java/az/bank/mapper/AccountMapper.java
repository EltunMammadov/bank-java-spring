package az.bank.mapper;

import az.bank.dto.AccountDto;
import az.bank.dto.CreateAccountDto;
import az.bank.model.Account;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper {
    Account dtoToAccount(CreateAccountDto createAccountDto);

    AccountDto accountToDto(Account account);
}
