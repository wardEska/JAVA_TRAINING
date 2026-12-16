package com.lev2.entity;

import com.lev2.entity.base.IdentityBaseEntity;
import com.lev2.entity.dto.base.BaseEntityDto;
import com.lev2.helper.table.names.TableNames;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = TableNames.book)
public class Book extends IdentityBaseEntity{
    @Setter
    @Getter
    @Column(name = "title")
    @NotBlank(message = "Title is required")
    private String title;
    @Getter
    @Setter
    @Column(name = "author")
    @NotBlank(message = "author is required")
    private String author;
    @Getter
    @Setter
    @Positive(message = "Price must be greater than zero")
    @Column(name = "price")
    private Double price;

    public Book(Integer id , String title, String author, Double price) {
        super(id);
        this.setTitle(title);
        this.setAuthor(author);
        this.setPrice(price);
    }

    public Book(){}
}
