package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.model.BodyModel;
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

    @PostMapping("/batchCreate")
    public List<BodyModel> batchCreate(@RequestBody List<BodyModel> bodyList) {
        return serviceBody.batchCreate(bodyList);
    }

    @PostMapping("/update/{id}")
    public Body update(@PathVariable("id") Long id,
                            @RequestBody Body body) {
        return serviceBody.update(id,body);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceBody.delete(id);
    }

}
