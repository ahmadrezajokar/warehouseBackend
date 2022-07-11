package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Product;
import bikes.bdood.warehouse.service.ServiceProduct;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/product")
public class ControllerProduct {

    private final ServiceProduct serviceProduct;

    public ControllerProduct(ServiceProduct serviceProduct) {
        this.serviceProduct = serviceProduct;
    }

    @GetMapping("/get")
    public List<Product> getData (){
        return serviceProduct.getData();
    }

    @PostMapping("/create")
    public Product getCreate (@RequestBody Product product){
        return serviceProduct.Create(product);
    }


}
