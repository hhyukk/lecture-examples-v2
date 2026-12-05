package com.growmighty.lectures.firstday.tangledmonolith.order.presentation;

import com.growmighty.lectures.firstday.tangledmonolith.order.application.OrderConsistencyView;
import com.growmighty.lectures.firstday.tangledmonolith.order.application.OrderItemCommand;
import com.growmighty.lectures.firstday.tangledmonolith.order.application.OrderResult;
import com.growmighty.lectures.firstday.tangledmonolith.order.application.OrderService;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

// order/presentation/ 으로 옮기기
@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResult> getOrders() {
        return orderService.getOrders();
    }

    // 요청 DTO 를 application 의 커맨드 DTO 로 바꿔서 서비스에 넘기기
    @PostMapping
    public OrderResult placeOrder(@RequestBody OrderCreationRequest request) {
        List<OrderItemCommand> commands = request.requests().stream()
                .map(OrderItemRequest::toCommand)
                .toList();
        return orderService.placeOrder(request.userId(), commands);
    }

    @GetMapping("/{orderId}/inspect")
    public OrderConsistencyView inspectOrder(@PathVariable Long orderId) {
        return orderService.inspectOrder(orderId);
    }

    @PatchMapping("/{orderId}/orderItems/{orderItemId}/price")
    public void changeOrderItemPrice(@PathVariable Long orderId, @PathVariable Long orderItemId, @RequestParam BigDecimal price) {
        orderService.changeItemPrice(orderId, orderItemId, price);
    }

    @PatchMapping("/{orderId}/orderItems/{orderItemId}/quantity")
    public void changeOrderItemQuantity(@PathVariable Long orderId, @PathVariable Long orderItemId, @RequestParam int quantity) {
        orderService.changeItemQuantity(orderId, orderItemId, quantity);
    }

    public record OrderCreationRequest(@NonNull Long userId, @NonNull List<OrderItemRequest> requests) {

    }

    public record OrderItemRequest(@NonNull Long productId, @NonNull Integer quantity) {
        public OrderItemCommand toCommand() {
            return new OrderItemCommand(productId, quantity);
        }
    }
}
