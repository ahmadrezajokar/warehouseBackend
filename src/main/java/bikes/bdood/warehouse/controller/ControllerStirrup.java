package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.model.SaddleModel;
import bikes.bdood.warehouse.model.StirrupModel;
import bikes.bdood.warehouse.service.ServiceStirrup;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/stirrup")
public class ControllerStirrup {

    private final ServiceStirrup serviceStirrup;

    public ControllerStirrup(ServiceStirrup serviceStirrup) {
        this.serviceStirrup = serviceStirrup;
    }

    @GetMapping("/get")
    public List<Stirrup> getData (){
        return serviceStirrup.getData();
    }

    @PostMapping("/create")
    public Stirrup create(@RequestBody Stirrup stirrup){
        return serviceStirrup.Create(stirrup);
    }

    @PostMapping("/update/{id}")
    public Stirrup update(@PathVariable("id") Long id,
                            @RequestBody Stirrup stirrup) {
        return serviceStirrup.update(id,stirrup);
    }
    @PostMapping("/batchCreate")
    public List<StirrupModel> batchCreate(@RequestBody List<StirrupModel> stirrupModels) {
        return serviceStirrup.batchCreate(stirrupModels);
    }
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceStirrup.delete(id);
    }

}
