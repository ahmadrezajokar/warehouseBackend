package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.service.ServiceLock;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/wareHouse/lock")
public class ControllerLock {

    private final ServiceLock serviceLock;

    public ControllerLock(ServiceLock serviceLock) {
        this.serviceLock = serviceLock;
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
