package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.service.ServiceRoles;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/role")
public class ControllerRole {

    private final ServiceRoles serviceRoles;

    public ControllerRole(ServiceRoles serviceRoles) {
        this.serviceRoles = serviceRoles;
    }

    @GetMapping("/get")
    public List<Roles> getAllDataUser() {
        return serviceRoles.getData();
    }

    @PostMapping("/create")
    public Roles createUser(@RequestBody Roles roles) {
        return serviceRoles.create(roles);
    }


    @PostMapping("/update/{id}")
    public Roles updateUser(@PathVariable("id") Long id,
                            @RequestBody Roles roles) {
        return serviceRoles.update(id, roles);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceRoles.delete(id);
    }


}
