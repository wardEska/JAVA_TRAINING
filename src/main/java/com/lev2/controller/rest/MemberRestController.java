package com.lev2.controller.rest;

import com.lev2.entity.Member;
import com.lev2.controller.rest.base.BaseRestController;
import com.lev2.service.services.MemberService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/members")
public class MemberRestController extends BaseRestController<Integer , Member, Member> {
    public MemberRestController(MemberService service) {
        super(service);
    }
}
