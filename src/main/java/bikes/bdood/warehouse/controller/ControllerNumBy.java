package bikes.bdood.warehouse.controller;


import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.service.ServiceNumBy;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping(path = "/wareHouse/numBy")
public class ControllerNumBy {

    private final ServiceNumBy serviceNumBy;


    public ControllerNumBy(ServiceNumBy serviceNumBy) {
        this.serviceNumBy = serviceNumBy;
    }

    @GetMapping("/get")
    public List<NumBy> getData() {
        return serviceNumBy.getData();
    }

    @PostMapping("/create")
    public NumBy getCreate(@RequestBody NumBy numBy) {
        return serviceNumBy.Create(numBy);
    }
}
