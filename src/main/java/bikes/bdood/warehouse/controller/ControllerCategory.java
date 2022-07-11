package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.service.ServiceCategory;
import bikes.bdood.warehouse.service.ServiceProduct;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/category")
public class ControllerCategory {

    private final ServiceCategory serviceCategory;

    public ControllerCategory(ServiceCategory serviceCategory) {
        this.serviceCategory = serviceCategory;
    }

    @GetMapping("/get")
    public List<Category> getData (){
        return serviceCategory.getData();
    }

    @PostMapping("/create")
    public Category getCreate (@RequestBody Category category){
        return serviceCategory.Create(category);
    }


}
