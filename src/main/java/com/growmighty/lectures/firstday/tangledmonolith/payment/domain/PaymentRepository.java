package com.growmighty.lectures.firstday.tangledmonolith.payment.domain;

// 이 파일 → payment/domain/ (save) + infrastructure/ 에 PaymentJpaRepository, PaymentRepositoryAdapter 새로 만들기
public interface PaymentRepository {
    Payment save(Payment payment);
}
