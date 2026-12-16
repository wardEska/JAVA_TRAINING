package com.lev2.bo.implementations;

import com.lev2.bo.base.BaseBoImpl;
import com.lev2.bo.bos.MemberBo;
import com.lev2.dao.dao.MemberDAO;
import com.lev2.repo.repositories.MemberRepo;
import com.lev2.entity.dto.MemberDto;
import org.springframework.stereotype.Service;

@Service
public class MemberBoImpl extends BaseBoImpl<Integer , MemberDto , MemberDAO> implements MemberBo {

    public MemberBoImpl(MemberDAO dao) {
        super(dao);
    }
}
