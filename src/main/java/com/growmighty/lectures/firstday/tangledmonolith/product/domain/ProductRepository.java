package com.growmighty.lectures.firstday.tangledmonolith.product.domain;

import java.util.Optional;

// 이 파일 → product/domain/ (save, findById) + infrastructure/ 에 ProductJpaRepository, ProductRepositoryAdapter 새로 만들기
public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long productId);
}
