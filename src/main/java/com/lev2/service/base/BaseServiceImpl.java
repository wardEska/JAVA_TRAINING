package com.lev2.service.base;

import com.lev2.bo.base.BaseBo;
import com.lev2.common.dto.PagedResult;
import com.lev2.entity.base.BaseEntity;
import com.lev2.common.exception.NotFoundException;
import com.lev2.entity.dto.base.BaseEntityDto;

import java.util.List;
import java.util.Map;

public class BaseServiceImpl<
        K ,
        DTO extends BaseEntityDto<K>,
        BO extends BaseBo<K , DTO>
        >
        implements BaseService<K, DTO> {

    protected final BO bo;

    public BaseServiceImpl(BO bo) {
        this.bo = bo;
    }
    @Override
    public DTO insert(DTO item){
        return this.bo.insert(item);
    }
    @Override
    public void update(DTO item) throws NotFoundException {
        this.bo.update(item);
    }

    @Override
    public void partialUpdate(K id ,DTO item) throws NotFoundException {
        this.bo.partialUpdate(id , item);
    }

    @Override
    public DTO getById(K id){
        return  this.bo.getById(id);
    }

    @Override
    public List<DTO> findAll() {
        return this.bo.findAll();
    }

    @Override
    public PagedResult<DTO> search(Map<String, Object> filters) {
        return this.bo.search(filters);
    }

    @Override
    public long getCount(Map<String, Object> filters) {
        return this.bo.getCount(filters);
    }

    @Override
    public boolean checkExists(K id){
        return this.bo.checkExists(id);
    }

    @Override
    public void delete(K id) throws NotFoundException {
        this.bo.delete(id);
    }

}
