package com.growmighty.lectures.firstday.tangledmonolith.common.response;

import com.fasterxml.jackson.annotation.JsonInclude;

// 성공이면 error, 실패면 data 가 null 이라 JSON 에서 빼야 { success, data } / { success, error } 모양이 된다
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        T data,
        ErrorDetail error) {
    public static <T> ApiResponse<T> ok(T data){
        return new ApiResponse<>(true, data, null);
    }
    public static ApiResponse<Void> ok(){
        return new ApiResponse<>(true, null, null);
    }
    public static ApiResponse<Void> fail(String code, String message){
        return new ApiResponse<>(false, null, new ErrorDetail(code, message));
    }
    public record ErrorDetail(String code, String message){}
}
