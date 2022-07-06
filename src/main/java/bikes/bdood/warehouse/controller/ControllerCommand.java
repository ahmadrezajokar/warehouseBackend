package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.service.ServiceCommand;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/wareHouse/command")
public class ControllerCommand {

    private final ServiceCommand serviceCommand;

    public ControllerCommand(ServiceCommand serviceCommand) {
        this.serviceCommand = serviceCommand;
    }

    @GetMapping("/get")
    public List<Command> getData() {
        return serviceCommand.getData();
    }

    @PostMapping("/create")
    public Command getCreate(@RequestBody Command command) {
        return serviceCommand.Create(command);
    }

}
