package com.lev2.common.dto;

import org.springframework.http.HttpStatus;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public record ApiResponse<T>(int status, String message , T data ) {

    private static final ExecutorService VIRTUAL_EXECUTOR =
            Executors.newVirtualThreadPerTaskExecutor();

    public static <T> ApiResponse success(T data){
        return new ApiResponse(HttpStatus.OK.value(), "Success" , data);
    }

    public static <T>  CompletableFuture<ApiResponse<T>> successFuture(T data){
        return CompletableFuture.supplyAsync(()->{
            var thread = Thread.currentThread();
            System.out.println("Thread name: " + thread.getName());
            System.out.println("Is virtual: " + thread.isVirtual());
            return success(data);
        },VIRTUAL_EXECUTOR);

    }
    public static <T> ApiResponse success(String message){
        return new ApiResponse(HttpStatus.OK.value() , message ,null);
    }
    public static <T> ApiResponse noContent(){
        return new ApiResponse(HttpStatus.NO_CONTENT.value() , null ,null);
    }
    public static <T> ApiResponse created(String message , T data){
        return new ApiResponse(HttpStatus.CREATED.value() , message ,data);
    }

    public static <T> CompletableFuture<ApiResponse<T>> createdFuture(String message , T data){
        return CompletableFuture.supplyAsync(()->created(message , data));
    }

    public static <T> ApiResponse error(HttpStatus status , String message){
        return new ApiResponse(status.value() , message ,null);
    }

    public static <T> CompletableFuture<ApiResponse> errorFuture(HttpStatus status , String message){
        return CompletableFuture.supplyAsync(()->error(status , message));

    }


}
