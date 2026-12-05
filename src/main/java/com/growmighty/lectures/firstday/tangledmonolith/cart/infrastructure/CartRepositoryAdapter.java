package com.growmighty.lectures.firstday.tangledmonolith.cart.infrastructure;

import com.growmighty.lectures.firstday.tangledmonolith.cart.domain.Cart;
import com.growmighty.lectures.firstday.tangledmonolith.cart.domain.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CartRepositoryAdapter implements CartRepository {
    private final CartJpaRepository cartJpaRepository;
    @Override
    public Cart save(Cart cart) {
        return cartJpaRepository.save(cart);
    }
}
