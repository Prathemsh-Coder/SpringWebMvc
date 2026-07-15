package com.example.SpringBootWebTutorialApplication.advices;


import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

@RestControllerAdvice
public class GlobalResponseHandler implements ResponseBodyAdvice<Object>
{

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
        // it is for support if it is true then spring know that it is transforming controller response by using the below beforeBodyWrite method and then send to the client
    }

    @Override
    public @Nullable Object beforeBodyWrite(@Nullable Object body, MethodParameter returnType, MediaType selectedContentType, Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request, ServerHttpResponse response) {

        // this is the method where controller response come and then transformation happen and reseult is send back here @Nullable Object body is the actual Object return by controller

        if(body instanceof ApiResponse<?>) // this is used when already a  ApiResponse object came from Exception , when error occured
            return body;

        return new ApiResponse<>(body); //this is normal success response , It wrap response of epi intp ApiResponse and send ex EmployeeDto from Get/employee/id then it
        //wrap normal EmployeeDto inn ApiResponse
    }
}
