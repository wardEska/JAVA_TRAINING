package com.lev2.bo.bos;

import com.lev2.bo.base.BaseBo;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;

import java.util.List;

public interface LoanBo extends BaseBo<Integer, LoanDto> {
    List<Loan> findOverdueLoans();

}
