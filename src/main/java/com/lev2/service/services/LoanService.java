package com.lev2.service.services;

import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import com.lev2.service.base.BaseService;

import java.util.List;

public interface LoanService extends BaseService<Integer, LoanDto> {
    List<Loan> findOverdueLoans();
}
