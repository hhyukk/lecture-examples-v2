package com.growmighty.lectures.firstday.tangledmonolith.order.presentation;

import com.growmighty.lectures.firstday.tangledmonolith.common.response.ApiResponse;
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
// common/response/ 에 ApiResponse<T> 를 새로 만들고, 아래 5개 메서드가 모두 ApiResponse 를 반환하게 바꾸기
//  - 모양: 성공 { "success": true, "data": … } / 실패 { "success": false, "error": { "code", "message" } }
//  - 반환값이 없는 void 메서드 2개도 감싸야 검증 테스트를 통과한다
@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public ApiResponse<List<OrderResult>> getOrders() {
        return ApiResponse.ok(orderService.getOrders());
    }

    // 요청 DTO 를 application 의 커맨드 DTO 로 바꿔서 서비스에 넘기기
    @PostMapping
    public ApiResponse<OrderResult> placeOrder(@RequestBody OrderCreationRequest request) {
        List<OrderItemCommand> commands = request.requests().stream()
                .map(OrderItemRequest::toCommand)
                .toList();
        return ApiResponse.ok(orderService.placeOrder(request.userId(), commands));
    }

    @GetMapping("/{orderId}/inspect")
    public ApiResponse<OrderConsistencyView> inspectOrder(@PathVariable Long orderId) {
        return ApiResponse.ok(orderService.inspectOrder(orderId));
    }

    @PatchMapping("/{orderId}/orderItems/{orderItemId}/price")
    public ApiResponse<Void> changeOrderItemPrice(@PathVariable Long orderId, @PathVariable Long orderItemId, @RequestParam BigDecimal price) {
        orderService.changeItemPrice(orderId, orderItemId, price);
        return ApiResponse.ok();
    }

    @PatchMapping("/{orderId}/orderItems/{orderItemId}/quantity")
    public ApiResponse<Void> changeOrderItemQuantity(@PathVariable Long orderId, @PathVariable Long orderItemId, @RequestParam int quantity) {
        orderService.changeItemQuantity(orderId, orderItemId, quantity);
        return ApiResponse.ok();
    }

    public record OrderCreationRequest(@NonNull Long userId, @NonNull List<OrderItemRequest> requests) {

    }

    public record OrderItemRequest(@NonNull Long productId, @NonNull Integer quantity) {
        public OrderItemCommand toCommand() {
            return new OrderItemCommand(productId, quantity);
        }
    }
}
