package com.supermarket.supermarket.aspect;

import com.supermarket.supermarket.annotation.Restock;
import com.supermarket.supermarket.dto.product.ProductResponse;
import com.supermarket.supermarket.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class InventoryAspect {

    private final ProductRepository productRepo;

    @AfterReturning(value = "@annotation(restock)", returning = "product")
    public void addStock(Restock restock, ProductResponse product) {
        log.info("AOP MAGIC: Restocking product {} by {}", product.getName(), restock.amount());
        productRepo.incrementStock(product.getId(), restock.amount());
    }
}
