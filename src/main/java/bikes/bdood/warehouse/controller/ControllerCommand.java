package bikes.bdood.warehouse.controller;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.CommandModel;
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

    @PostMapping("/batchCreate")
    public List<CommandModel> batchCreate(@RequestBody List<CommandModel> backWheels) {
        return serviceCommand.batchCreate(backWheels);
    }

    @PostMapping("/create")
    public Command getCreate(@RequestBody Command command) {
        return serviceCommand.Create(command);
    }

    @PostMapping("/update/{id}")
    public Command update(@PathVariable("id") Long id,
                            @RequestBody Command command) {
        return serviceCommand.update(id,command);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable("id") Long id) {
        serviceCommand.delete(id);
    }
}
