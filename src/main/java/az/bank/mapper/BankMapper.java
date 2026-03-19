package az.bank.mapper;

import az.bank.dto.BankDto;
import az.bank.dto.CreateBankDto;
import az.bank.model.Bank;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface BankMapper {
    Bank dtoToBank(CreateBankDto createBankDto);

    BankDto bankToDto(Bank bank);
}
