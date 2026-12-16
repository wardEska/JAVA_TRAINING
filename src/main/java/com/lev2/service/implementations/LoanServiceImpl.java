package com.lev2.service.implementations;

import com.lev2.bo.bos.LoanBo;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import com.lev2.service.base.BaseServiceImpl;
import com.lev2.service.services.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanServiceImpl extends BaseServiceImpl<Integer , LoanDto, LoanBo> implements LoanService {

    @Autowired
    public LoanServiceImpl(LoanBo bo ) {
        super(bo);
    }

    @Override
    public List<Loan> findOverdueLoans() {
        return this.bo.findOverdueLoans();
    }
}
