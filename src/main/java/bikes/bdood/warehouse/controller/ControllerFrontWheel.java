package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.service.ServiceFrontWheel;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/frontWheel")
public class ControllerFrontWheel {

    private final ServiceFrontWheel serviceFrontWheel;

    public ControllerFrontWheel(ServiceFrontWheel serviceFrontWheel) {
        this.serviceFrontWheel = serviceFrontWheel;
    }

    @GetMapping("/get")
    public List<FrontWheel> getData() {
        return serviceFrontWheel.getData();
    }

    @PostMapping("/create")
    public FrontWheel getCreate(@RequestBody FrontWheel frontWheel) {
        return serviceFrontWheel.Create(frontWheel);
    }

}
