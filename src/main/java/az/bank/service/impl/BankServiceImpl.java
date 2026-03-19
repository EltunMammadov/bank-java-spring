package az.bank.service.impl;

import az.bank.dto.BankDto;
import az.bank.dto.CreateBankDto;
import az.bank.mapper.BankMapper;
import az.bank.model.Bank;
import az.bank.repository.BankRepository;
import az.bank.service.BankService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BankServiceImpl implements BankService {
    private final BankRepository bankRepository;
    private final BankMapper bankMapper;

    @Override
    @Transactional
    public void createBank(CreateBankDto createBankDto) {
        Optional<Bank> bankName = bankRepository.findByBankName(createBankDto.getBankName());
        if (bankName.isPresent()) {
            throw new RuntimeException();
        }
        Bank bank = bankMapper.dtoToBank(createBankDto);
        bankRepository.save(bank);
    }

    @Override
    public List<BankDto> findAllBank() {
        return bankRepository.findAll().stream().map(bankMapper::bankToDto).toList();
    }

    @Override
    public BankDto findBankById(Long id) {
        return bankRepository.findById(id).stream().map(bankMapper::bankToDto).findAny().orElseThrow(RuntimeException::new);
    }

    @Override
    @Transactional
    public void updateBank(CreateBankDto createBankDto, Long id) {
        Bank entity = bankRepository.findById(id).orElseThrow(RuntimeException::new);
        entity.setBankName(createBankDto.getBankName());
        bankRepository.save(entity);

    }

    @Override
    public void deleteBank(Long id) {
        bankRepository.deleteById(id);
    }
}
