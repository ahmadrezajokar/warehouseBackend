package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.service.ServiceLock;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/lock")
public class ControllerLock {

    private final ServiceLock serviceLock;

    public ControllerLock(ServiceLock serviceLock) {
        this.serviceLock = serviceLock;
    }
    @GetMapping("/get")
    public List<Lock> getData (){
        return serviceLock.getData();
    }

    @PostMapping("/create")
    public Lock getCreate (@RequestBody Lock lock){
        return serviceLock.Create(lock);
    }


}
