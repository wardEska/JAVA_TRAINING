package com.lev2.dao.implementations;

import com.lev2.dao.base.BaseDAOImpl;
import com.lev2.dao.dao.BookDAO;
import com.lev2.entity.dto.BookDto;
import com.lev2.repo.repositories.BookRepo;
import org.springframework.stereotype.Service;

@Service
public class BookDAOImpl extends BaseDAOImpl<Integer , BookDto , BookRepo> implements BookDAO {
    public BookDAOImpl(BookRepo repo) {
        super(repo);
    }
}
