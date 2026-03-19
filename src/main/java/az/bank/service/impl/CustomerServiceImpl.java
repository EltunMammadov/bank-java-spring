package az.bank.service.impl;

import az.bank.dto.CreateCustomerDto;
import az.bank.dto.CustomerDto;
import az.bank.exception.BadRequestException;
import az.bank.exception.CustomerNotFoundException;
import az.bank.exception.ErrorCodes;
import az.bank.genericSearch.CustomSpecification;
import az.bank.genericSearch.SearchCriteria;
import az.bank.mapper.CustomerMapper;
import az.bank.model.Bank;
import az.bank.model.Customer;
import az.bank.repository.BankRepository;
import az.bank.repository.CustomerRepository;
import az.bank.service.CustomerService;
import jakarta.persistence.criteria.Join;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final BankRepository bankRepository;

    @Override
    @Transactional
    public void createCustomer(Long bankId, CreateCustomerDto createCustomerDto) {
        Bank bank = bankRepository.findById(bankId).orElseThrow(RuntimeException::new);
        Optional<Customer> byName = customerRepository.findByName(createCustomerDto.getName());
        if (byName.isPresent()) {
            throw new RuntimeException();
        }
        Customer customer = customerMapper.dtoToCustomer(createCustomerDto);
        customer.setBank(bank);
        customerRepository.save(customer);
    }

    @Override
    public Page<Customer> searchByName(Long bankId, List<SearchCriteria> searchCriteria, Pageable pageable) {
        List<SearchCriteria> name = searchCriteria.stream()
                .filter(criteria -> !criteria.getKey().equals("name")).toList();
        CustomSpecification<Customer> customSpecification = new CustomSpecification<>(searchCriteria);

        Specification<Customer> marketIdSpec = (root, query, criteriaBuilder) -> {
            Join<Customer, Bank> marketBranches = root.join("bank");
            return criteriaBuilder.equal(marketBranches.get("id"), bankId);
        };
        return customerRepository.findAll(customSpecification.and(marketIdSpec), pageable);
    }

    @Override
    public List<CustomerDto> findALLCustomer() {
        return customerRepository.findAll().stream().map(customerMapper::customerToDto).toList();
    }

    @Override
    public CustomerDto findCustomerById(Long id) {
        return customerRepository.findById(id)
                .stream().map(customerMapper::customerToDto).findAny()
                .orElseThrow(() -> new BadRequestException(ErrorCodes.CUSTOMER_ID_INVALID,id));
    }

    @Override
    @Transactional
    public void updateCustomer(CreateCustomerDto createCustomerDto, Long id) {
        Customer customer = customerRepository.findById(id).orElseThrow(RuntimeException::new);
        customer.setName(createCustomerDto.getName());
        customer.setSurname(createCustomerDto.getSurname());
        customer.setEmail(createCustomerDto.getEmail());
        customer.setPhoneNumber(createCustomerDto.getPhoneNumber());
        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
