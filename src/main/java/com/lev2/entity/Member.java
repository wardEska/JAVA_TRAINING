package com.lev2.entity;

import com.lev2.entity.base.IdentityBaseEntity;
import com.lev2.entity.dto.base.BaseEntityDto;
import com.lev2.helper.table.names.TableNames;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = TableNames.member)
public class Member extends IdentityBaseEntity {
    @Column(name = "name")
    private String name;
    @Column(name = "email")
    private String email;
    @Column(name = "phone_number")
    private String phoneNumber;

    public Member(Integer id, String name, String email, String phoneNumber) {
        super(id);
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Member(){}

}
