package com.supermarket.supermarket.listener;

import com.supermarket.supermarket.event.SaleCompletedEvent;
import com.supermarket.supermarket.service.StockService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class InventoryListener {

    private final StockService stockService;

    @EventListener
    @Async
    public void handleSale(SaleCompletedEvent event) {
        log.info("EVENT RECEIVED: Reducing stock for product {} by {}", event.productId(), event.quantity());
        stockService.reduceStock(event.productId(), event.quantity());
    }
}
