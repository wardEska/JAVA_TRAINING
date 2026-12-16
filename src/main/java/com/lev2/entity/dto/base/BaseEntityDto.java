package com.lev2.entity.dto.base;

public interface BaseEntityDto<K> {
    boolean isIdHasValue();
    K getId();

}
