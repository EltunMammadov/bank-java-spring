package az.bank.controller;

import az.bank.dto.BankDto;
import az.bank.dto.CreateBankDto;
import az.bank.service.BankService;
import az.bank.service.TranslationRepoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/v1")
@Valid
public class BankController {
    private final BankService bankService;
    private final TranslationRepoService translationRepoService;

    @PostMapping
    public void createBank(@RequestBody CreateBankDto createBankDto) {
        bankService.createBank(createBankDto);
    }

    @GetMapping
    public List<BankDto> findAllBank() {
        return bankService.findAllBank();
    }

    @GetMapping("/{id}")
    public BankDto findByIdBank(@PathVariable(name = "id") Long id) {
        return bankService.findBankById(id);
    }

    @GetMapping("/translate")
    public String get(@RequestHeader (name = "Accept-Language") String lang,
                      @RequestParam(name = "name") String name) {
        return translationRepoService.findByKey("hello",new Locale(lang),name).get();
    }

    @PutMapping("/{id}")
    public void updateBank(@RequestBody CreateBankDto createBankDto, @PathVariable(name = "id") Long id) {
        bankService.updateBank(createBankDto, id);
    }

    @DeleteMapping("/{id}")
    public void deleteBank(@PathVariable(name = "id") Long id) {
        bankService.deleteBank(id);
    }
}
