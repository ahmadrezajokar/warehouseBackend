package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/backWheel")
public class ControllerBackWheel {

    private final ServiceBackWheel serviceBackWheel;

    public ControllerBackWheel(ServiceBackWheel serviceBackWheel) {
        this.serviceBackWheel = serviceBackWheel;
    }
    @GetMapping("/get")
    public List<BackWheel> getData (){
        return serviceBackWheel.getData();
    }

    @PostMapping("/create")
    public BackWheel getCreate (@RequestBody BackWheel backWheel){
        return serviceBackWheel.Create(backWheel);
    }


}
