package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BikesToUserForm;
import bikes.bdood.warehouse.entity.RoleToUserForm;
import bikes.bdood.warehouse.entity.Users;
import bikes.bdood.warehouse.service.ServiceRoles;
import bikes.bdood.warehouse.service.ServiceUsers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/user")
public class ControllerUser {

    private final ServiceUsers serviceUsers;

    public ControllerUser(ServiceUsers serviceUsers) {
        this.serviceUsers = serviceUsers;
    }

    @GetMapping("/get")
    public List<Users> getAllDataUser() {
        return serviceUsers.getData();
    }

    @PostMapping("/create")
    public Users createUser(@RequestBody Users userS) {
        return serviceUsers.create(userS);
    }

    @PostMapping("/update/{codeMili}")
    public Users updateUser(@RequestBody Users users,
                            @PathVariable("codeMili") String codemili) {
        return serviceUsers.update(codemili,users);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceUsers.deleteUser(id);
    }

    @PostMapping("/role/addToUser")
    public ResponseEntity<?>addRoleToUser(@RequestBody RoleToUserForm form){
        serviceUsers.addRoleToUsers(form.getCodeMile(), form.getRoleName());
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get/{codeMili}")
    public List<Users> getByCodeMili(@PathVariable("codeMili") String s){
        return serviceUsers.getcodemili(s);
    }

}
