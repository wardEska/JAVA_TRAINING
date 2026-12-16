package com.lev2.service.implementations;

import com.lev2.bo.bos.MemberBo;
import com.lev2.entity.dto.MemberDto;
import com.lev2.service.base.BaseServiceImpl;
import com.lev2.service.services.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MemberServiceImpl extends BaseServiceImpl<Integer , MemberDto , MemberBo> implements MemberService {
    @Autowired
    public MemberServiceImpl(MemberBo bo) {
        super(bo);
    }
}
