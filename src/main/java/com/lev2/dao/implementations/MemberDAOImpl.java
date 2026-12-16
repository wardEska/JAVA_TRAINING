package com.lev2.dao.implementations;

import com.lev2.dao.base.BaseDAOImpl;
import com.lev2.dao.dao.MemberDAO;
import com.lev2.entity.dto.MemberDto;
import com.lev2.repo.repositories.MemberRepo;
import org.springframework.stereotype.Service;

@Service
public class MemberDAOImpl extends BaseDAOImpl<Integer , MemberDto, MemberRepo> implements MemberDAO {
    public MemberDAOImpl(MemberRepo repo) {
        super(repo);
    }
}
