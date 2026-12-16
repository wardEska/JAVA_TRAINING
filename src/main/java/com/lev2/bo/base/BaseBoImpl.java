package com.lev2.bo.base;

import com.lev2.common.dto.PagedResult;
import com.lev2.common.exception.NotFoundException;
import com.lev2.dao.base.BaseDAO;
import com.lev2.entity.dto.base.BaseEntityDto;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Map;

public class BaseBoImpl<
        K ,
        DTO extends BaseEntityDto<K>,
        DAO extends BaseDAO<K,DTO>
        >  implements BaseBo<K,DTO>{
    protected final DAO dao;

    public BaseBoImpl(DAO dao) {
        this.dao = dao;
    }

    @Override
    @Transactional
    public DTO insert(DTO item){
        return this.dao.insert(item);
    }

    @Override
    @Transactional
    public void update(DTO item) throws NotFoundException {
        this.dao.update(item);
    }

    @Transactional
    @Override
    public void partialUpdate(K id ,DTO item) throws NotFoundException {
        this.dao.partialUpdate(id , item);
    }

    @Override
    public DTO getById(K id){
        return  this.dao.getById(id);
    }

    @Override
    public List<DTO> findAll() {
        return this.dao.findAll();
    }

    @Override
    public PagedResult<DTO> search(Map<String, Object> filters) {
        return this.dao.search(filters);
    }

    @Override
    public long getCount(Map<String, Object> filters) {
        return this.dao.getCount(filters);
    }

    @Override
    public boolean checkExists(K id){
        return this.dao.checkExists(id);
    }

    @Transactional
    @Override
    public void delete(K id) throws NotFoundException {
        this.dao.delete(id);
    }

}
