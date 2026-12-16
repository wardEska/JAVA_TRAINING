package com.lev2.controller.thymeleaf;

import com.lev2.controller.thymeleaf.base.BaseController;
import com.lev2.entity.Book;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import com.lev2.service.base.BaseService;
import com.lev2.service.services.BookService;
import com.lev2.service.services.LoanService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("loan")
public class LoanController extends BaseController<Integer , Loan, LoanDto, LoanService> {

    public LoanController(LoanService service) {
        super(service, Loan.class , LoanDto.class);
    }
}
