package az.bank.mapper;

import az.bank.dto.CreateCustomerDto;
import az.bank.dto.CustomerDto;
import az.bank.model.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
@Mapper(componentModel = "spring",unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerMapper {

    Customer dtoToCustomer(CreateCustomerDto createCustomerDto);

    CustomerDto customerToDto(Customer customer);
}
