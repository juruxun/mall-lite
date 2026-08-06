package com.blake.malllite.common.excetion;

import com.blake.malllite.common.Result;
import com.blake.malllite.common.ResultCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//全局异常处理器
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public Result<Void>handleBusinessException(BusinessException e){

        log.error("系统异常",e);

        return Result.error(
                ResultCode.PARAM_ERROR,
                e.getMessage()
        );
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<String> handleValidException(
            MethodArgumentNotValidException e
    ){

        String message = e.getBindingResult()
                        .getFieldError()
                        .getDefaultMessage();
        log.warn("业务异常{}",e.getMessage());
        return Result.error(
                ResultCode.PARAM_ERROR,
                message
        );

    }
    @ExceptionHandler(Exception.class)
    public Result<String> handleException(Exception e){

        log.error("系统未知异常",e);
        return Result.error(
                ResultCode.SERVER_ERROR,
                "系统异常"
        );
    }

}
