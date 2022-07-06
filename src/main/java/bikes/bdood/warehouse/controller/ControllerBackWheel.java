package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.service.ServiceBackWheel;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/wareHouse/backWheel")
public class ControllerBackWheel {

    private final ServiceBackWheel serviceBackWheel;

    public ControllerBackWheel(ServiceBackWheel serviceBackWheel) {
        this.serviceBackWheel = serviceBackWheel;
    }
//    @GetMapping("/get")
//    public List<Products> getData (){
//        return serviceProducts.getData();
//    }
//
//    @PostMapping("/create")
//    public Products getCreate (@RequestBody Products products){
//        return serviceProducts.Create(products);
//    }
//

}
