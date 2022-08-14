package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.model.CommandModel;
import bikes.bdood.warehouse.model.FrontWheelModel;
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

    @PostMapping("/update/{id}")
    public FrontWheel update(@PathVariable("id") Long id,
                            @RequestBody FrontWheel frontWheel) {
        return serviceFrontWheel.update(id,frontWheel);
    }

    @PostMapping("/batchCreate")
    public List<FrontWheelModel> batchCreate(@RequestBody List<FrontWheelModel> frontWheelModels) {
        return serviceFrontWheel.batchCreate(frontWheelModels);
    }
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceFrontWheel.delete(id);
    }

}
