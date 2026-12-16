package com.lev2.controller.rest;

import com.lev2.entity.Book;
import com.lev2.controller.rest.base.BaseRestController;
import com.lev2.entity.dto.BookDto;
import com.lev2.service.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;

@RestController
@RequestMapping("api/v1/books")
public class BookRestController extends BaseRestController<Integer , BookDto, BookService> {
    @Autowired
    public BookRestController(BookService service, ExecutorService executorService) {
        super(service, executorService);
    }
}
