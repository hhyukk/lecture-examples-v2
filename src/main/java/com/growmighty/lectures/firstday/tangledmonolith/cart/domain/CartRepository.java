package com.growmighty.lectures.firstday.tangledmonolith.cart.domain;

import java.util.Optional;

// 이 파일 → cart/domain/ (save) + infrastructure/ 에 CartJpaRepository, CartRepositoryAdapter 새로 만들기
//  findByUserId 는 지금 쓰는 곳이 없다.
public interface CartRepository  {
    Cart save(Cart cart);
}
