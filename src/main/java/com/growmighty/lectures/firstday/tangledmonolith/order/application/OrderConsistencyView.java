package com.growmighty.lectures.firstday.tangledmonolith.order.application;

import java.math.BigDecimal;

// order/application/ 으로 옮기기
public record OrderConsistencyView(
        Long orderId,
        BigDecimal storedTotal,
        BigDecimal recalculatedTotal,
        boolean consistent
) {
}
