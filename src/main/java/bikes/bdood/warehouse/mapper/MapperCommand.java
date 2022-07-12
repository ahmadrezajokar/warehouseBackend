package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.model.CommandModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperCommand {


    CommandModel EntityToModel(Command command);

    Command ModelToEntity (CommandModel commandModel);


    List<CommandModel> EntitiesToModels(List<Command> commands);

    List<Command> ModelsToEntities(List<CommandModel> commandModels);




}
