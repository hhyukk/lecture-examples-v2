package com.growmighty.lectures.firstday.tangledmonolith.seller.domain;

// 이 파일 → seller/domain/ (save) + infrastructure/ 에 SellerJpaRepository, SellerRepositoryAdapter 새로 만들기
public interface SellerRepository {
    Seller save(Seller seller);
}
