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

public class BaseRestController<K , T extends BaseEntity<K> , DTO extends BaseEntityDto>  {
    protected final BaseService<K,T,DTO> service;

    public BaseRestController(BaseService<K,T,DTO> service) {
        this.service = service;
    }
    @GetMapping("all")
    public CompletableFuture<ApiResponse<List<DTO>>>  getAll(){
        return ApiResponse.successFuture(this.service.findAll()) ;
    }
    @GetMapping("")
    public CompletableFuture<ApiResponse<PagedResult<DTO>>> get(@RequestParam Map<String , Object> params){

        return ApiResponse.successFuture(this.service.search(params));
    }
    @GetMapping("{id}")
    public CompletableFuture<ApiResponse<DTO>> get(@PathVariable K id){
        return ApiResponse.successFuture(this.service.getById(id));
    }

    @PostMapping("")
    public CompletableFuture<ApiResponse<DTO>> post(@RequestBody DTO item){
        return ApiResponse.createdFuture("Created Successfully" ,this.service.insert(item) );
    }

    @PutMapping("")
    public CompletableFuture put(@RequestBody DTO item){
        return CompletableFuture.runAsync(()->this.service.update(item))
                .thenApply(res ->ApiResponse.success("Updated Successfully"));

    }

    @PatchMapping("{id}")
    public CompletableFuture patch(@PathVariable K id ,  @RequestBody DTO item){
        return CompletableFuture.runAsync(()->this.service.partialUpdate(id,item))
                .thenApply(res ->ApiResponse.success("Updated Successfully"));
    }


    @DeleteMapping("{id}")
    public CompletableFuture delete(@PathVariable K id){
        return CompletableFuture.runAsync(()->this.service.delete(id))
                .thenApply(res ->ApiResponse.noContent());

    }

}
