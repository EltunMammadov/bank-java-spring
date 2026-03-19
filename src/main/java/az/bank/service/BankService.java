package az.bank.service;

import az.bank.dto.BankDto;
import az.bank.dto.CreateBankDto;

import java.util.List;

public interface BankService {
    void createBank(CreateBankDto createBankDto);

    List<BankDto> findAllBank();

    BankDto findBankById(Long id);

    void updateBank(CreateBankDto createBankDto, Long id);

    void deleteBank(Long id);

}
