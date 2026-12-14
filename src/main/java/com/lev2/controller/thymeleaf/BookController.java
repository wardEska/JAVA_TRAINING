package com.lev2.controller.thymeleaf;

import com.lev2.entity.Book;
import com.lev2.helper.QueryKeyWords;
import com.lev2.service.services.BookService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("book")
public class BookController {

    private final BookService service;
    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping("/list")
    public String bookList(@RequestParam(defaultValue = "1") int page,
                           @RequestParam(defaultValue = "10") int pageSize,
                           Model model){
        Map<String, Object> filters = new HashMap<>();
        filters.put(QueryKeyWords.PAGE, page);
        filters.put(QueryKeyWords.PAGE_SIZE, pageSize);

        model.addAttribute("result", service.search(filters));
        return "book/list";
    }

    @GetMapping("/form")
    public String insertBookView(Model model){
        return bookView(model , new Book());

    }
    @GetMapping("/form/{id}")
    public String updateBookView(Model model,@PathVariable Integer id){
        var book = this.service.getById(id);
        return bookView(model , book);
    }

    private String bookView(Model model , Book book){
        model.addAttribute("book" , book);
        return "book/form";
    }

    @PostMapping("/upsert")
    public String upsertBook(Model model , @ModelAttribute Book book){
        if(!book.isIdHasValue()){
            this.service.insert(book);
        }else{
            this.service.partialUpdate(book.getId() , book);
        }
        return bookList(1,10, model);
    }


    @PostMapping("/details")
    public String bookDetails(HttpServletRequest request, Model model){
        var title = request.getParameter("title");
        var message = "We will process the book : " + title;
        model.addAttribute("message" , message);

        return "book/details";
    }
}
