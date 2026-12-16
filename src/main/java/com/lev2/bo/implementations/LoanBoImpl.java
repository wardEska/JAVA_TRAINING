package com.lev2.bo.implementations;

import com.lev2.bo.base.BaseBoImpl;
import com.lev2.bo.bos.LoanBo;
import com.lev2.common.exception.NotFoundException;
import com.lev2.dao.dao.BookDAO;
import com.lev2.dao.dao.LoanDAO;
import com.lev2.dao.dao.MemberDAO;
import com.lev2.entity.Loan;
import com.lev2.entity.dto.LoanDto;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanBoImpl extends BaseBoImpl<Integer , LoanDto, LoanDAO> implements LoanBo {
    private final BookDAO bookDAO;
    private final MemberDAO memberDAO;

    public LoanBoImpl(LoanDAO dao, BookDAO bookDAO, MemberDAO memberDAO) {
        super(dao);
        this.bookDAO = bookDAO;
        this.memberDAO = memberDAO;
    }


    @Transactional
    @Override
    public LoanDto insert(LoanDto loan){
        this.canLoad(loan);
        return super.insert(loan);
    }


    @Transactional
    @Override
    public void update(LoanDto loan){
        this.canLoad(loan);
        super.update(loan);
    }
    @Transactional
    @Override
    public void partialUpdate(Integer id , LoanDto loan){
        this.canLoad(loan);
        super.partialUpdate(id , loan);
    }

    public void canLoad(LoanDto loan){
        if(loan.bookId() != null){
            var isBookExists = this.bookDAO.checkExists(loan.bookId());
            if(!isBookExists)
                throw new NotFoundException("No book found for id : " + loan.bookId());
        }
        if(loan.memberId() != null){
            var isMemberExists = this.memberDAO.checkExists(loan.memberId());
            if(!isMemberExists)
                throw new NotFoundException("No Member found for id : " + loan.memberId());
        }

    }

    @Override
    public List<Loan> findOverdueLoans() {
        return this.dao.findOverdueLoans();
    }
}
