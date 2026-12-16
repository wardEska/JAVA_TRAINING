package com.lev2.rest.base;

import com.lev2.common.dto.ApiResponse;
import com.lev2.common.dto.PagedResult;
import com.lev2.controller.rest.base.BaseRestController;
import com.lev2.entity.dto.BookDto;
import com.lev2.service.services.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import static org.mockito.Mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class BaseControllerTest {
    @Mock
    BookService service;
    private ExecutorService executorService;
    @Mock BookDto dto;
    @Mock
    private PagedResult<BookDto> pagedResult;

    private BaseRestController<Integer, BookDto, BookService> controller;


    @BeforeEach
    void setup(){
        executorService = Executors.newVirtualThreadPerTaskExecutor();
        controller = new BaseRestController<>(service, executorService);
    }

    @Test
    void getAll_shouldReturnAllItems(){
        List<BookDto> expected = List.of(dto);
        when(service.findAll()).thenReturn(expected);

        CompletableFuture<ApiResponse<List<BookDto>>> result = controller.getAll();

        assertNotNull(result);

        ApiResponse<List<BookDto>> response = result.join();
        List<BookDto> data = response.data();


        assertEquals(expected , data);

        verify(service, times(1)).findAll();

    }

    @Test
    void get_shouldReturnPagedResult(){

        Map<String, Object> params = Map.of(
                "page", 1,
                "pageSize", 10,
                "orderBy", "id"
        );

        when(service.search(params)).thenReturn(pagedResult);

        var result = controller.get(params);

        assertNotNull(result);

        var response = result.join();
        var data = response.data();

        assertEquals(data , pagedResult);

        verify(service, times(1)).search(params);

    }

}