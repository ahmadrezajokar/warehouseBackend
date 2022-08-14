package bikes.bdood.warehouse.controller;


import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.service.ServiceBikes;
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

    @PostMapping("/update/{id}")
    public Bikes update(@PathVariable("id") Long id,
                        @RequestBody Bikes bikes) {
        return serviceBikes.update(id,bikes);
    }

    @GetMapping("/get/{numberBikes}")
    public List<Bikes> findByNumberBikes(@PathVariable("numberBikes") Long numberBikes){
        return serviceBikes.findByNumberBikes(numberBikes);
    }


    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceBikes.deleteUser(id);
    }


}
