package com.growmighty.lectures.firstday.tangledmonolith.order.application;

public record OrderItemCommand(
        Long productId,
        int quantity
) {
}
