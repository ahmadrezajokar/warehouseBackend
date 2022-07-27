package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import bikes.bdood.warehouse.service.ServiceDocuments;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/documents")
public class ControllerDocuments {

    private final ServiceDocuments serviceDocuments;

    public ControllerDocuments(ServiceDocuments serviceDocuments) {
        this.serviceDocuments = serviceDocuments;
    }
    @GetMapping("/get")
    public List<Documents> getData (){
        return serviceDocuments.getData();
    }

    @PostMapping("/create")
    public Documents create(@RequestBody Documents documents){
        return serviceDocuments.Create(documents);
    }


}
