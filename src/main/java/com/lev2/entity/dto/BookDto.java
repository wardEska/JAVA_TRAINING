package com.lev2.entity.dto;

import com.lev2.entity.dto.base.BaseEntityDto;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto implements BaseEntityDto<Integer> {

    private Integer id;
    private String title;
    private String author;
    private Double price;

    @Override
    public boolean isIdHasValue() {
        return this.getId() != null && this.getId() > 0;
    }
}