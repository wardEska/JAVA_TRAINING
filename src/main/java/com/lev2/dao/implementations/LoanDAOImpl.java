package com.lev2.dao.implementations;

import com.lev2.dao.base.BaseDAOImpl;
import com.lev2.dao.dao.LoanDAO;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import com.lev2.repo.repositories.LoanRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanDAOImpl extends BaseDAOImpl<Integer , LoanDto, LoanRepo> implements LoanDAO {
    public LoanDAOImpl(LoanRepo repo) {
        super(repo);
    }

    @Override
    public List<Loan> findOverdueLoans() {
        return this.repo.findOverdueLoans();
    }
}
