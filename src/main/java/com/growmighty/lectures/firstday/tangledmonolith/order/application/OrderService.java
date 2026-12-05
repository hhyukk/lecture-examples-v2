package com.growmighty.lectures.firstday.tangledmonolith.order.application;

import com.growmighty.lectures.firstday.tangledmonolith.order.domain.Money;
import com.growmighty.lectures.firstday.tangledmonolith.order.domain.Order;
import com.growmighty.lectures.firstday.tangledmonolith.order.domain.OrderItem;
import com.growmighty.lectures.firstday.tangledmonolith.order.domain.OrderRepository;
import com.growmighty.lectures.firstday.tangledmonolith.payment.domain.Payment;
import com.growmighty.lectures.firstday.tangledmonolith.payment.application.PaymentService;
import com.growmighty.lectures.firstday.tangledmonolith.product.domain.Product;
import com.growmighty.lectures.firstday.tangledmonolith.product.application.ProductService;
import com.growmighty.lectures.firstday.tangledmonolith.user.application.UserService;
import com.growmighty.lectures.firstday.tangledmonolith.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

// order/application/ 으로 옮기기
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserService userService;
    private final ProductService productService;
    private final PaymentService paymentService;

    // application 이 presentation 의 요청 DTO(OrderController.OrderItemRequest)를 받고 있다 → 안쪽 계층이 바깥 계층을 아는 상태
    //  application 에 커맨드 DTO 를 만들고 placeOrder 가 그걸 받게 바꾸기
    @Transactional
    public OrderResult placeOrder(Long userId, List<OrderItemCommand> commands) {
        User user = userService.getUser(userId);

        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemCommand command : commands) {
            Product product = productService.decreaseStock(command.productId(), command.quantity());
            orderItems.add(OrderItem.create(product.getName(), product.getPrice(), product.getId(), command.quantity()));
        }

        Order order = Order.create(user.getId(), orderItems);

        Payment payment = paymentService.pay(order.getTotalAmount().getValue());
        order.completePayment(payment.getId());

        Order savedOrder = orderRepository.save(order);
        return new OrderResult(savedOrder.getId());
    }

    public List<OrderResult> getOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(e -> new OrderResult(e.getId())).toList();
    }

    @Transactional
    public void changeItemPrice(Long orderId, Long orderItemId, BigDecimal newPrice) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주문입니다. orderId=" + orderId));

        order.changeItemPrice(orderItemId, newPrice);
    }

    @Transactional
    public void changeItemQuantity(Long orderId, Long orderItemId, int newQuantity) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주문입니다. orderId=" + orderId));

        order.changeItemQuantity(orderItemId, newQuantity);
    }

    @Transactional(readOnly = true)
    public OrderConsistencyView inspectOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 주문입니다. orderId=" + orderId));

        Money storedTotal = order.getTotalAmount();

        Money recalculatedTotal = order.getItems().stream()
                .map(item -> item.getPrice().times(item.getQuantity()))
                .reduce(Money.zero(), Money::plus);

        boolean consistent = storedTotal.isSameAmount(recalculatedTotal);
        return new OrderConsistencyView(orderId, storedTotal.getValue(), recalculatedTotal.getValue(), consistent);
    }
}
