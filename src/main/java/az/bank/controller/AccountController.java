package az.bank.controller;

import az.bank.dto.AccountDto;
import az.bank.dto.CreateAccountDto;
import az.bank.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/{bankId}/customer/{customerId}/account/v1")
@Valid
public class AccountController {
    private final AccountService accountService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public void createAccount(@PathVariable(name = "customerId") Long bankId,
                              @PathVariable(name = "bankId") Long customerId,
                              @Valid @RequestBody CreateAccountDto createAccountDto) {
        accountService.createAccount(bankId, customerId, createAccountDto);
    }

    @GetMapping
    public List<AccountDto> findAllAccount() {
        return accountService.findAllAccount();
    }

    @GetMapping("/{id}")
    public AccountDto findByIdAccount(@PathVariable(name = "id") Long id) {
        return accountService.findAccountById(id);
    }

    @PutMapping("/{id}")
    public void updateAccount(@PathVariable(name = "customerId") Long customerId, @RequestBody CreateAccountDto createAccountDto) {
        accountService.updateAccount(customerId, createAccountDto);
    }

    @DeleteMapping("/{id}")
    public void deleteAccount(@PathVariable(name = "id") Long id) {
        accountService.deleteAccount(id);
    }
}
