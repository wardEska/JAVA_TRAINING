package com.lev2.repo.implementations;

import com.lev2.repo.base.JPQLRepoImpl;
import com.lev2.repo.repositories.MemberRepo;
import com.lev2.entity.Member;
import com.lev2.entity.dto.MemberDto;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;

@Repository
public class MemberRepoImpl extends JPQLRepoImpl<Integer , Member, MemberDto> implements MemberRepo {
    public MemberRepoImpl(EntityManager entityManager) {
        super(entityManager, Member.class);
    }

    @Override
    protected MemberDto mapEntityToDto(Member item) {
        return new MemberDto(item.getId() , item.getName() , item.getEmail() , item.getPhoneNumber());
    }

    @Override
    protected Member mapDtoToEntity(MemberDto item) {
        return new Member(item.getId() , item.getName() , item.getEmail() , item.getPhoneNumber());
    }
}
