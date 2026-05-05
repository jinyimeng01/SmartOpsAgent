package com.example.model;

public class Result<T> {
    private String message;
    private T data;

    public static <T> Result<T> ok(T data) {
        Result<T> r = new Result<>();
        r.message = "OK";
        r.data = data;
        return r;
    }

    public static Result<?> error(String msg) {
        Result<?> r = new Result<>();
        r.message = msg;
        return r;
    }

    public String getMessage() { return message; }
    public T getData() { return data; }
}
