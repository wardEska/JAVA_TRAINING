package com.lev2.controller.thymeleaf;

import com.lev2.controller.thymeleaf.base.BaseController;
import com.lev2.entity.Book;
import com.lev2.entity.dto.BookDto;
import com.lev2.helper.QueryKeyWords;
import com.lev2.service.base.BaseService;
import com.lev2.service.services.BookService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("book")
public class BookController extends BaseController<Integer , Book , BookDto, BookService> {


    public BookController(BookService service) {
        super(service, Book.class , BookDto.class);
    }
}
