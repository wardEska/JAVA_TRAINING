package com.lev2.controller.rest.base;

import com.lev2.common.dto.ApiResponse;
import com.lev2.common.dto.PagedResult;
import com.lev2.entity.base.BaseEntity;
import com.lev2.entity.dto.base.BaseEntityDto;
import com.lev2.service.base.BaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;

public class BaseRestController<
        K ,
        DTO extends BaseEntityDto<K>,
        S extends BaseService<K,DTO>>  {
    protected final S service;
    private final ExecutorService virtualThreadExecutor;
    public BaseRestController(S service, ExecutorService executorService) {

        this.service = service;
        this.virtualThreadExecutor = executorService;
    }
    @GetMapping("all")
    public CompletableFuture<ApiResponse<List<DTO>>>  getAll(){
        return CompletableFuture.supplyAsync(()-> ApiResponse.success(this.service.findAll()) , virtualThreadExecutor);
    }
    @GetMapping("")
    public CompletableFuture<ApiResponse<PagedResult<DTO>>> get(@RequestParam Map<String , Object> params){

        return CompletableFuture.supplyAsync(()-> ApiResponse.success(this.service.search(params)) , virtualThreadExecutor);

    }
    @GetMapping("{id}")
    public CompletableFuture<ApiResponse<DTO>> get(@PathVariable K id){
        return CompletableFuture.supplyAsync(()-> ApiResponse.success(this.service.getById(id)) , virtualThreadExecutor);
    }

    @PostMapping("")
    public CompletableFuture<ApiResponse<DTO>> post(@RequestBody DTO item){
        return CompletableFuture.supplyAsync(()->
                        ApiResponse.created("Created Successfully",this.service.insert(item))
                        , virtualThreadExecutor);

    }

    @PutMapping("")
    public CompletableFuture<ApiResponse<Void>> put(@RequestBody DTO item){
        return CompletableFuture.runAsync(()->this.service.update(item) , virtualThreadExecutor)
                .thenApplyAsync(res-> ApiResponse.success("Updated Successfully"));

    }

    @PatchMapping("{id}")
    public CompletableFuture<ApiResponse<Void>> patch(@PathVariable K id ,  @RequestBody DTO item){
        return CompletableFuture.runAsync(()->this.service.partialUpdate(id,item) , virtualThreadExecutor)
                .thenApplyAsync(res-> ApiResponse.success("Updated Successfully"));
    }


    @DeleteMapping("{id}")
    public CompletableFuture<ApiResponse<Void>> delete(@PathVariable K id){
        return CompletableFuture.runAsync(()->this.service.delete(id))
                .thenApply(res ->ApiResponse.noContent());

    }

}
