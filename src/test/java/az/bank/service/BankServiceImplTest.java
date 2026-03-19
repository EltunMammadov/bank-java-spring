package az.bank.service;

import az.bank.mapper.BankMapper;
import az.bank.repository.BankRepository;
import az.bank.service.impl.BankServiceImpl;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith((MockitoExtension.class))
public class BankServiceImplTest {
    @InjectMocks
    private BankServiceImpl bankService;
    @Mock
    private BankRepository bankRepository;
    @Mock
    private BankMapper bankMapper;
}
