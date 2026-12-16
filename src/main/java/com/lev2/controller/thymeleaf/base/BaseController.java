package com.lev2.controller.thymeleaf.base;

import com.lev2.entity.base.BaseEntity;
import com.lev2.entity.dto.base.BaseEntityDto;
import com.lev2.helper.QueryKeyWords;
import com.lev2.service.base.BaseService;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class BaseController <
        K ,
        T extends BaseEntity<K> ,
        DTO extends BaseEntityDto<K>,
        S extends BaseService<K , DTO>
        >
{
    protected final S service;
    private final Class<T> entityClass;
    private final  Class<DTO> dotClass;

    public BaseController(S service, Class<T> entityClass, Class<DTO> dtoClass) {
        this.service = service;
        this.entityClass = entityClass;
        this.dotClass = dtoClass;
    }

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int page,
                       @RequestParam(defaultValue = "10") int pageSize,
                       Model model) {

        Map<String, Object> filters = new HashMap<>();
        filters.put(QueryKeyWords.PAGE, page);
        filters.put(QueryKeyWords.PAGE_SIZE, pageSize);

        var res = service.search(filters);
        model.addAttribute("result", res);


        return this.entityClass.getSimpleName().toLowerCase() + "/list";
    }

    @GetMapping("/form")
    public String insertFormView(Model model){
        try{
            return formView(model , this.dotClass.getDeclaredConstructor().newInstance());
        }catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException ex){
            throw new RuntimeException("Can't initiate the dto : " + ex.getMessage());
        }

    }

    @GetMapping("/form/{id}")
    public String updateFormView(Model model, @PathVariable K id){
        var dto = this.service.getById(id);
        return formView(model , dto);
    }


    private String formView(Model model, DTO dto){
        model.addAttribute(entityClass.getSimpleName().toLowerCase() , dto );
        return this.entityClass.getSimpleName().toLowerCase() + "/form";
    }

    @PostMapping("/upsert")
    public String upsertLoan(@ModelAttribute DTO dto){
        if(dto.isIdHasValue()){
            this.service.insert(dto);
        }else{
            this.service.partialUpdate(dto.getId() , dto);
        }

        return "redirect:/" + this.entityClass.getSimpleName().toLowerCase() + "/list";
    }
}
