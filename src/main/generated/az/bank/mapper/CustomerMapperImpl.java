package az.bank.mapper;

import az.bank.dto.CreateCustomerDto;
import az.bank.dto.CustomerDto;
import az.bank.dto.CustomerDto.CustomerDtoBuilder;
import az.bank.model.Customer;
import az.bank.model.Customer.CustomerBuilder;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-03-20T14:16:10+0400",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 20.0.2.1 (Amazon.com Inc.)"
)
@Component
public class CustomerMapperImpl implements CustomerMapper {

    @Override
    public Customer dtoToCustomer(CreateCustomerDto createCustomerDto) {
        if ( createCustomerDto == null ) {
            return null;
        }

        CustomerBuilder customer = Customer.builder();

        customer.name( createCustomerDto.getName() );
        customer.surname( createCustomerDto.getSurname() );
        customer.email( createCustomerDto.getEmail() );
        customer.phoneNumber( createCustomerDto.getPhoneNumber() );

        return customer.build();
    }

    @Override
    public CustomerDto customerToDto(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDtoBuilder customerDto = CustomerDto.builder();

        customerDto.id( customer.getId() );
        customerDto.name( customer.getName() );
        customerDto.surname( customer.getSurname() );
        customerDto.email( customer.getEmail() );
        customerDto.phoneNumber( customer.getPhoneNumber() );

        return customerDto.build();
    }
}
