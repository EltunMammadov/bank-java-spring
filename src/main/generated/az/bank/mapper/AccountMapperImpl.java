package az.bank.mapper;

import az.bank.dto.AccountDto;
import az.bank.dto.AccountDto.AccountDtoBuilder;
import az.bank.dto.CreateAccountDto;
import az.bank.model.Account;
import az.bank.model.Account.AccountBuilder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T14:16:10+0400",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 20.0.2.1 (Amazon.com Inc.)"
)
@Component
public class AccountMapperImpl implements AccountMapper {

    @Override
    public Account dtoToAccount(CreateAccountDto createAccountDto) {
        if ( createAccountDto == null ) {
            return null;
        }

        AccountBuilder account = Account.builder();

        account.accountNumber( createAccountDto.getAccountNumber() );
        account.accountType( createAccountDto.getAccountType() );
        account.balance( createAccountDto.getBalance() );

        return account.build();
    }

    @Override
    public AccountDto accountToDto(Account account) {
        if ( account == null ) {
            return null;
        }

        AccountDtoBuilder<?, ?> accountDto = AccountDto.builder();

        accountDto.id( account.getId() );
        accountDto.accountNumber( account.getAccountNumber() );
        accountDto.accountType( account.getAccountType() );
        accountDto.balance( account.getBalance() );

        return accountDto.build();
    }
}
