package com.growmighty.lectures.firstday.tangledmonolith;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// common/exception/GlobalExceptionHandler(@RestControllerAdvice)를 만들어 예외를 실패 ApiResponse 로 바꾸기
//  - 지금 던지는 예외: IllegalArgumentException(없는 주문, 상품, 유저, 항목, 음수 금액), IllegalStateException(재고 부족, 상품 없는 주문)
//  - 예외마다 HTTP 상태 코드도 정하기 (본문에 success:false 를 넣는 것만으로는 상태 코드가 바뀌지 않는다)
@SpringBootApplication
public class TangledMonolithApplication {

	public static void main(String[] args) {
		SpringApplication.run(TangledMonolithApplication.class, args);
	}

}
