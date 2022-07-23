package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Body;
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
    public Body create(@RequestBody Body body) {
        return serviceBody.Create(body);
    }


    @RequestMapping(value = "/users/{id}")
    public List<Body> getUser(@PathVariable long id) {
        return serviceBody.getBody(id);
    }
    @PostMapping("/creates")
    public List<Body> creates(@RequestBody List<Body> body) {
        return serviceBody.Creates(body);
    }
}
