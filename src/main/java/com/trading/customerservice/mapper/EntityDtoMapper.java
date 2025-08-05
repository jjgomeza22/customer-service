package com.trading.customerservice.mapper;

import com.trading.customerservice.domain.Ticker;
import com.trading.customerservice.dto.CustomerInformation;
import com.trading.customerservice.dto.Holding;
import com.trading.customerservice.dto.StockTradeRequest;
import com.trading.customerservice.dto.StockTradeResponse;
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

    public static PortfolioItem toPortfolioItem(Integer customerId, Ticker ticker) {
        var portfolioItem = new PortfolioItem();
        portfolioItem.setCustomerId(customerId);
        portfolioItem.setTicker(ticker);
        portfolioItem.setQuantity(0);
        return portfolioItem;
    }

    public static StockTradeResponse toStockTradeResponse(StockTradeRequest request, Integer customerId, Integer balance) {
        return new StockTradeResponse(
                customerId,
                request.ticker(),
                request.price(),
                request.quantity(),
                request.action(),
                request.totalPrice(),
                balance
        );
    }
}
