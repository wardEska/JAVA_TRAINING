package com.lev2.bo.implementations;

import com.lev2.bo.base.BaseBoImpl;
import com.lev2.bo.bos.BookBo;
import com.lev2.dao.dao.BookDAO;
import com.lev2.entity.dto.BookDto;
import org.springframework.stereotype.Service;

@Service
public class BookBoImpl extends BaseBoImpl<Integer , BookDto , BookDAO> implements BookBo {
    public BookBoImpl(BookDAO dao) {
        super(dao);
    }
}
