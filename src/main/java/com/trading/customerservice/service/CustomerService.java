package com.trading.customerservice.service;

import com.trading.customerservice.dto.CustomerInformation;
import com.trading.customerservice.entity.Customer;
import com.trading.customerservice.exceptions.ApplicationExceptions;
import com.trading.customerservice.mapper.EntityDtoMapper;
import com.trading.customerservice.repository.CustomerRepository;
import com.trading.customerservice.repository.PortfolioItemRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;
    private final PortfolioItemRepository portfolioItemRepository;

    public CustomerService(CustomerRepository customerRepository, PortfolioItemRepository portfolioItemRepository) {
        this.customerRepository = customerRepository;
        this.portfolioItemRepository = portfolioItemRepository;
    }

    public Mono<CustomerInformation> getCustomerInformation(Integer customerId) {
        return this.customerRepository.findById(customerId)
                .switchIfEmpty(ApplicationExceptions.customerNotFound(customerId))
                .flatMap(this::buildCustomerInformation);
    }

    private Mono<CustomerInformation> buildCustomerInformation(Customer customer) {
        return this.portfolioItemRepository.findAllByCustomerId(customer.getId())
                .collectList()
                .map(items -> EntityDtoMapper.toCustomerInformation(customer, items));
    }
}
