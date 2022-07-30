package bikes.bdood.warehouse.controller;


import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.BikesToUserForm;
import bikes.bdood.warehouse.entity.RoleToUserForm;
import bikes.bdood.warehouse.service.ServiceBikes;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/bikes")
public class ControllerBikes {

    private final ServiceBikes serviceBikes;


    public ControllerBikes(ServiceBikes serviceBikes) {
        this.serviceBikes = serviceBikes;
    }

    @GetMapping("/get")
    public List<Bikes> getData() {
        return serviceBikes.getData();
    }

    @PostMapping("/create")
    public Bikes getCreate(@RequestBody Bikes bikes) {
        return serviceBikes.Create(bikes);
    }


}
