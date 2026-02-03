package com.supermarket.supermarket.service;

import com.supermarket.supermarket.dto.product.ProductRequest;
import com.supermarket.supermarket.dto.product.ProductResponse;
import com.supermarket.supermarket.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.transaction.annotation.Propagation.REQUIRES_NEW;

public interface ProductService {

    Page<ProductResponse> getAll(Specification<Product> spec, Pageable pageable);

    List<ProductResponse> getAllForDropdown();

    ProductResponse getById(Long id);

    ProductResponse create(ProductRequest product);

    ProductResponse update(Long id, ProductRequest product);

    @Transactional(propagation = REQUIRES_NEW)
    ProductResponse updateProductVersionInNewTransaction(Long id, ProductRequest request);

    void delete(Long id);

    List<ProductResponse> getLowStockProducts(Integer threshold);
}
