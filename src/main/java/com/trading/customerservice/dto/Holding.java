package com.trading.customerservice.dto;

import com.trading.customerservice.domain.Ticker;

public record Holding(
        Ticker ticker,
        Integer quantity
) {
}
