package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.BodyModel;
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
    public BackWheel create(@RequestBody BackWheel backWheel){
        return serviceBackWheel.Create(backWheel);
    }


    @PostMapping("/batchCreate")
    public List<BackWheelModel> batchCreate(@RequestBody List<BackWheelModel> backWheels) {
        return serviceBackWheel.batchCreate(backWheels);
    }
    @PostMapping("/update/{id}")
    public BackWheel update(@PathVariable("id") Long id,
                        @RequestBody BackWheel backWheel) {
        return serviceBackWheel.update(id,backWheel);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceBackWheel.delete(id);
    }
}
