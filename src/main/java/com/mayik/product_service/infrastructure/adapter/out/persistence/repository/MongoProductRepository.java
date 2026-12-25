package com.mayik.product_service.infrastructure.adapter.out.persistence.repository;

import com.mayik.product_service.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoProductRepository extends MongoRepository<ProductEntity, String> {
}
