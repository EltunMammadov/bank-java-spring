package az.bank.mapper;

import az.bank.dto.BankDto;
import az.bank.dto.BankDto.BankDtoBuilder;
import az.bank.dto.CreateBankDto;
import az.bank.model.Bank;
import az.bank.model.Bank.BankBuilder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T14:16:10+0400",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 20.0.2.1 (Amazon.com Inc.)"
)
@Component
public class BankMapperImpl implements BankMapper {

    @Override
    public Bank dtoToBank(CreateBankDto createBankDto) {
        if ( createBankDto == null ) {
            return null;
        }

        BankBuilder bank = Bank.builder();

        bank.bankName( createBankDto.getBankName() );

        return bank.build();
    }

    @Override
    public BankDto bankToDto(Bank bank) {
        if ( bank == null ) {
            return null;
        }

        BankDtoBuilder bankDto = BankDto.builder();

        bankDto.id( bank.getId() );
        bankDto.bankName( bank.getBankName() );

        return bankDto.build();
    }
}
