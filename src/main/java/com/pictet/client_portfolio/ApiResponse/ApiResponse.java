package com.pictet.client_portfolio.ApiResponse;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ApiResponse<T> {
    private String message;

    private String errorMessage;
    private T data;

    public ApiResponse(String m, T data){
        this.message = m;
        this.data = data;
    }

    public ApiResponse(String m, String err){
        this.errorMessage = err;
        this.message = m;
    }
}
