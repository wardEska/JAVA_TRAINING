package com.lev2.repo.repositories;

import com.lev2.repo.base.BaseRepo;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;

import java.util.List;

public interface LoanRepo extends BaseRepo<Integer , LoanDto> {
    List<Loan> findOverdueLoans();

}
