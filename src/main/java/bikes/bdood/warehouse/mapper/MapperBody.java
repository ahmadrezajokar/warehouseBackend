package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.model.BodyModel;
import bikes.bdood.warehouse.model.CommandModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperBody {


    BodyModel EntityToModel(Body body);

    Body ModelToEntity (BodyModel bodyModel);


    List<BodyModel> EntitiesToModels(List<Body> bodies);

    List<Body> ModelsToEntities(List<BodyModel> bodyModels);




}
