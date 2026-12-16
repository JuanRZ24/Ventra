package com.juanrz24.ventra.exception;


public class DuplicateSkuException extends RuntimeException {

    public DuplicateSkuException(String sku){
        super(sku + " duplicado");
    }
}
