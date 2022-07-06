package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.mapper.MapperCommand;
import bikes.bdood.warehouse.mapper.MapperNumBy;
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



}
