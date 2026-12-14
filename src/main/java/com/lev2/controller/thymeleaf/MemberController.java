package com.lev2.controller.thymeleaf;

import com.lev2.service.services.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("member")
public class MemberController  {

    public MemberController(MemberService service) {
    }
}
