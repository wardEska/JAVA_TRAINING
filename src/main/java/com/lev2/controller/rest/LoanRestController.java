package com.lev2.controller.rest;

import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import com.lev2.controller.rest.base.BaseRestController;
import com.lev2.service.services.LoanService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.ExecutorService;

@RestController
@RequestMapping("api/v1/loans")
public class LoanRestController extends BaseRestController<Integer , LoanDto, LoanService> {
    public LoanRestController(LoanService service, ExecutorService executorService) {
        super(service, executorService);
    }
}
