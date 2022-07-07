package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.service.ServiceSaddle;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/saddle")
public class ControllerSaddle {

    private final ServiceSaddle serviceSaddle;

    public ControllerSaddle(ServiceSaddle serviceSaddle) {
        this.serviceSaddle = serviceSaddle;
    }

    @GetMapping("/get")
    public List<Saddle> getData (){
        return serviceSaddle.getData();
    }

    @PostMapping("/create")
    public Saddle getCreate (@RequestBody Saddle saddle){
        return serviceSaddle.Create(saddle);
    }


}
