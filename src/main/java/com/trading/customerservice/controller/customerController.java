package com.trading.customerservice.controller;

import com.trading.customerservice.dto.CustomerInformation;
import com.trading.customerservice.dto.StockTradeRequest;
import com.trading.customerservice.dto.StockTradeResponse;
import com.trading.customerservice.service.CustomerService;
import com.trading.customerservice.service.TradeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("customers")
public class customerController {
    private final CustomerService customerService;
    private final TradeService tradeService;

    public customerController(CustomerService customerService, TradeService tradeService) {
        this.customerService = customerService;
        this.tradeService = tradeService;
    }

    @GetMapping("/{customerId}")
    public Mono<CustomerInformation> getCustomerInformation(@PathVariable Integer customerId) {
        return this.customerService.getCustomerInformation(customerId);
    }

    @PostMapping("/{customerId}/trade")
    public Mono<StockTradeResponse> trade(@PathVariable Integer customerId, @RequestBody Mono<StockTradeRequest> request) {
        return request
                .flatMap(req -> this.tradeService.trade(customerId, req));
    }
}
