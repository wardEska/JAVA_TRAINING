package com.lev2.controller.thymeleaf;

import com.lev2.controller.thymeleaf.base.BaseController;
import com.lev2.entity.Member;
import com.lev2.entity.dto.MemberDto;
import com.lev2.service.services.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("member")
public class MemberController extends BaseController<Integer , Member, MemberDto, MemberService> {

    public MemberController(MemberService service) {
        super(service, Member.class, MemberDto.class);
    }
}
