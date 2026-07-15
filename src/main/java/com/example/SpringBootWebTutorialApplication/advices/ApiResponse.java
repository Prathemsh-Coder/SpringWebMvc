package com.example.SpringBootWebTutorialApplication.advices;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonPropertyOrder({"timeStamp", "data", "error"})
public class ApiResponse<T>
{

    @JsonFormat(pattern = "HH:mm:ss dd/MM/yyyy")
    private LocalDateTime timeStamp;
    private T data;
    private ApiError error;



    public ApiResponse()
    {
        this.timeStamp = LocalDateTime.now(); //default this set timestamp
    }



    public ApiResponse(T data)
    {
        this();//call default to save timestamp and this constructor is use when  the succssfully data is return mean error will be null
        this.data = data;

    }

    public ApiResponse(ApiError error)
    {
        this();//call default constructor to set timestamp
        this.error = error; //this constructor is used when error is happen  mean data  will be null
    }

}
