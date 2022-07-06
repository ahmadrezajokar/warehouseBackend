package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.model.CommandModel;
import bikes.bdood.warehouse.model.FrontWheelModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperFrontWheel {


    FrontWheelModel EntityToModel(FrontWheel frontWheel);

    FrontWheel ModelToEntity (FrontWheelModel frontWheelModel);


    List<FrontWheelModel> EntitiesToModels(List<FrontWheel> frontWheels);

    List<FrontWheel> ModelsToEntities(List<FrontWheelModel> frontWheelModels);




}
