package com.trading.customerservice.dto;

import com.trading.customerservice.domain.Ticker;
import com.trading.customerservice.domain.TradeAction;

public record StockTradeRequest(
        Ticker ticker,
        Integer price,
        Integer quantity,
        TradeAction action
) {
    public Integer totalPrice(){
        return price * quantity;
    }
}
