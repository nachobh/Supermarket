package com.supermarket.supermarket.event;

public record SaleCompletedEvent(Long productId, Integer quantity) {}
