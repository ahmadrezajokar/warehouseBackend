package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.mapper.MapperCommand;
import bikes.bdood.warehouse.model.CommandModel;
import bikes.bdood.warehouse.repository.RepositoryCommand;
import bikes.bdood.warehouse.service.ServiceCommand;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCommandLmpl implements ServiceCommand {

    private final RepositoryCommand repositoryCommand;

    private final MapperCommand mapperCommand;

    public ServiceCommandLmpl(RepositoryCommand repositoryCommand, MapperCommand mapperCommand) {
        this.repositoryCommand = repositoryCommand;
        this.mapperCommand = mapperCommand;
    }


    public List<Command> getData() {
        return mapperCommand.ModelsToEntities(mapperCommand.EntitiesToModels(repositoryCommand.findAll()));
    }

    public Command Create(Command command) {
        return repositoryCommand.save(mapperCommand.ModelToEntity(mapperCommand.EntityToModel(command)));
    }

    public void delete(Long aLong) {
        repositoryCommand.deleteById(aLong);
    }

    @Override
    public List<CommandModel> batchCreate(List<CommandModel> backWheels) {
        return mapperCommand.EntitiesToModels(repositoryCommand.saveAll(mapperCommand.ModelsToEntities(backWheels)));
    }

    public Command update(Long id, Command command) {
        Command command1 = repositoryCommand.findById(id).orElseThrow();
        command1.setCreate(command.getCreate());
        command1.setUpdate(command.getUpdate());
        command1.setBikes(command.getBikes());
        command1.setAnInt(command.getAnInt());
        command1.setName(command.getName());
        return repositoryCommand.save(command1);
    }

}
