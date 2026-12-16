package com.lev2.dao.base;

import com.lev2.common.dto.PagedResult;
import com.lev2.common.exception.InvalidOperationException;
import com.lev2.common.exception.NotFoundException;
import com.lev2.entity.dto.base.BaseEntityDto;
import com.lev2.repo.base.BaseRepo;

import java.util.List;
import java.util.Map;

public class BaseDAOImpl <K , DTO extends BaseEntityDto<K>, R extends BaseRepo<K , DTO>> implements BaseDAO<K , DTO> {
    protected final R repo;

    public BaseDAOImpl(R repo) {
        this.repo = repo;
    }

    @Override
    public DTO insert(DTO dto) throws InvalidOperationException {
        return this.repo.insert(dto);
    }

    @Override
    public void update(DTO dto) throws NotFoundException {
        this.repo.update(dto);
    }

    @Override
    public void partialUpdate(K id, DTO dto) throws NotFoundException {
        this.repo.partialUpdate(id , dto);
    }

    @Override
    public DTO getById(K id) throws NotFoundException {
        return this.repo.getById(id);
    }

    @Override
    public List<DTO> findAll() {
        return this.repo.findAll();
    }

    @Override
    public PagedResult<DTO> search(Map<String, Object> filters) {
        return this.repo.search(filters);
    }

    @Override
    public long getCount(Map<String, Object> filters) {
        return this.repo.getCount(filters);
    }

    @Override
    public boolean checkExists(K id) {
        return this.repo.checkExists(id);
    }

    @Override
    public void delete(K id) throws NotFoundException {

    }
}
