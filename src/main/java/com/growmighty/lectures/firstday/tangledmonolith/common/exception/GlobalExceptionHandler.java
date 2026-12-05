package com.growmighty.lectures.firstday.tangledmonolith.common.exception;

import com.growmighty.lectures.firstday.tangledmonolith.common.response.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// common/exception/GlobalExceptionHandler(@RestControllerAdvice)를 만들어 예외를 실패 ApiResponse 로 바꾸기
//  - 지금 던지는 예외: IllegalArgumentException(없는 주문·상품·유저·항목, 음수 금액), IllegalStateException(재고 부족, 상품 없는 주문)
//  - 예외마다 HTTP 상태 코드도 정하기 (본문에 success:false 를 넣는 것만으로는 상태 코드가 바뀌지 않는다)
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.fail("INVALID_REQUEST", e.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<Void>> handleIllegalState(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ApiResponse.fail("CONFLICT", e.getMessage()));
    }

}
