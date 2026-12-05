package com.growmighty.lectures.firstday.tangledmonolith.order.domain;

import java.util.List;
import java.util.Optional;

// 이 파일 → order/domain/ (save, findAll, findById) + infrastructure/ 에 OrderJpaRepository, OrderRepositoryAdapter 새로 만들기
public interface OrderRepository {
    Order save(Order order);
    List<Order> findAll();
    Optional<Order> findById(Long orderId);
}
