package com.trading.customerservice.dto;

import com.trading.customerservice.domain.Ticker;
import com.trading.customerservice.domain.TradeAction;

public record StockTradeResponse(
        Integer customerId,
        Ticker ticker,
        Integer price,
        Integer quantity,
        TradeAction action,
        Integer totalPrice,
        Integer balance
) {
}
