package com.mayik.product_service.infrastructure.adapter.in.web;

import com.mayik.product_service.infrastructure.adapter.out.persistence.repository.MongoProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final MongoProductRepository repository;

    @GetMapping("/check-stock")
    public boolean checkStock(@RequestParam Long productId, @RequestParam Integer quantity) {
        // Por simplicidad en este paso, buscamos por ID (convertido a String para Mongo)
        // En un caso real, mapearíamos a Dominio primero
        return repository.findById(productId.toString())
                .map(p -> p.getStock() >= quantity)
                .orElse(false);
    }
}
