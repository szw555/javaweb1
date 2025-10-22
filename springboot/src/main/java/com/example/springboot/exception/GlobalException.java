package com.example.springboot.exception;

import com.example.springboot.Common.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalException
{
    @ExceptionHandler(ServiceException.class)
    @ResponseBody
    public Result serviceexception(ServiceException e)
    {
        return Result.error(e.getCode(), e.getMessage());
    }
}
