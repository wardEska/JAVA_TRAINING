package com.lev2.dao.dao;

import com.lev2.dao.base.BaseDAO;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;

import java.util.List;

public interface LoanDAO extends BaseDAO<Integer , LoanDto> {
    List<Loan> findOverdueLoans();
}
