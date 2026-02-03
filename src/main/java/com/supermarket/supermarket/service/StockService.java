package com.supermarket.supermarket.service;

import java.util.List;

import com.supermarket.supermarket.dto.saleDetail.SaleDetailRequest;
import com.supermarket.supermarket.model.Product;
import com.supermarket.supermarket.model.SaleDetail;

public interface StockService {
    List<Product> validateAndReduceStockBatch(List<SaleDetailRequest> details);

    List<Product> validateStockBatch(List<SaleDetailRequest> details);

    void reduceStock(Long productId, Integer quantity);

    void restoreStockBatch(List<SaleDetail> existingDetails);
}