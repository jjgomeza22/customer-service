package com.trading.customerservice.mapper;

import com.trading.customerservice.dto.CustomerInformation;
import com.trading.customerservice.dto.Holding;
import com.trading.customerservice.entity.Customer;
import com.trading.customerservice.entity.PortfolioItem;

import java.util.List;

public class EntityDtoMapper {
    public static CustomerInformation toCustomerInformation(Customer customer, List<PortfolioItem> items) {
        var holdings = items.stream()
                .map(item -> new Holding(item.getTicker(), item.getQuantity()))
                .toList();

        return new CustomerInformation(
                customer.getId(),
                customer.getName(),
                customer.getBalance(),
                holdings
        );
    }
}
