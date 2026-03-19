package az.bank.service;

import az.bank.dto.CreateCustomerDto;
import az.bank.dto.CustomerDto;
import az.bank.genericSearch.SearchCriteria;
import az.bank.model.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CustomerService {
    void createCustomer(Long bankId, CreateCustomerDto createCustomerDto);

    Page<Customer> searchByName(Long bankId, List<SearchCriteria> searchCriteria, Pageable pageable);

    List<CustomerDto> findALLCustomer();

    CustomerDto findCustomerById(Long id);

    void updateCustomer(CreateCustomerDto createCustomerDto, Long id);

    void deleteCustomer(Long id);
}
