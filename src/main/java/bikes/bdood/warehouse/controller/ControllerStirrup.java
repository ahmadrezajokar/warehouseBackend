package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import bikes.bdood.warehouse.service.ServiceStirrup;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/stirrup")
public class ControllerStirrup {

    private final ServiceStirrup serviceStirrup;

    public ControllerStirrup(ServiceStirrup serviceStirrup) {
        this.serviceStirrup = serviceStirrup;
    }

    @GetMapping("/get")
    public List<Stirrup> getData (){
        return serviceStirrup.getData();
    }

    @PostMapping("/create")
    public Stirrup getCreate (@RequestBody Stirrup stirrup){
        return serviceStirrup.Create(stirrup);
    }


}
