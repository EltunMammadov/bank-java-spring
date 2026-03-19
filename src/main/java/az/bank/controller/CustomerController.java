package az.bank.controller;

import az.bank.dto.CreateCustomerDto;
import az.bank.dto.CustomerDto;
import az.bank.genericSearch.SearchCriteria;
import az.bank.model.Customer;
import az.bank.service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/bank/{bankId}/customer/v1")
@Valid
public class CustomerController {
    private final CustomerService customerService;

    @PostMapping
    public void createCustomer(@PathVariable(name = "bankId") Long bankId, @RequestBody CreateCustomerDto createCustomerDto) {
        customerService.createCustomer(bankId, createCustomerDto);
    }

    @PostMapping("/search")
    public Page<Customer> search(@PathVariable(name = "bankId") Long bankId,
                                 @RequestBody List<SearchCriteria> searchCriteria,
                                 Pageable pageable) {
        return customerService.searchByName(bankId,searchCriteria,pageable);
    }

    @GetMapping
    public List<CustomerDto> findAllCustomer() {
        return customerService.findALLCustomer();
    }

    @GetMapping("/{id}")
    public CustomerDto findByIdCustomer(@PathVariable(name = "id") Long id) {
        return customerService.findCustomerById(id);
    }

    @PutMapping("/{id}")
    public void updateCustomer(@RequestBody CreateCustomerDto createCustomerDto,
                               @PathVariable(name = "id") Long id) {
        customerService.updateCustomer(createCustomerDto, id);
    }

    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable(name = "id") Long id) {
        customerService.deleteCustomer(id);
    }
}
