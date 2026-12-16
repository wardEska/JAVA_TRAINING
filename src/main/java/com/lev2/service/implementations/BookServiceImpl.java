package com.lev2.service.implementations;

import com.lev2.bo.bos.BookBo;
import com.lev2.entity.dto.BookDto;
import com.lev2.service.base.BaseServiceImpl;
import com.lev2.service.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl extends BaseServiceImpl<Integer , BookDto, BookBo> implements BookService {
    @Autowired
    public BookServiceImpl(BookBo bo) {
        super(bo);
    }
}
