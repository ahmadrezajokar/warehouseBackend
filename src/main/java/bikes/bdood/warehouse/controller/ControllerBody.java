package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.service.ServiceBody;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/body")
public class ControllerBody {

    private final ServiceBody serviceBody;

    public ControllerBody(ServiceBody serviceBody) {
        this.serviceBody = serviceBody;
    }

    @GetMapping("/get")
    public List<Body> getData() {
        return serviceBody.getData();
    }

    @PostMapping("/create")
    public Body getCreate(@RequestBody Body body) {
        return serviceBody.Create(body);
    }
}
