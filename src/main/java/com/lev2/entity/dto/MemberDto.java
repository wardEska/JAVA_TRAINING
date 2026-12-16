package com.lev2.entity.dto;

import com.lev2.entity.dto.base.BaseEntityDto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MemberDto implements BaseEntityDto<Integer> {

    private Integer id;
    private String name;
    private String email;
    private String phoneNumber;


    @Override
    public boolean isIdHasValue() {
        return this.getId() != null && this.getId() > 0;
    }

    @Override
    public Integer getId() {
        return this.id;
    }
}