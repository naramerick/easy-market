package com.nara.marketapi.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.validation.FieldError;
import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.HashMap;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarErrosDeValidacao(
        MethodArgumentNotValidException ex) {

            Map<String, String> erros = new HashMap<>();

            for (FieldError erro : ex.getBindingResult().getFieldErrors()){
                erros.put(erro.getField(), erro.getDefaultMessage());
            }

            return ResponseEntity.badRequest().body(erros);

        }

}
