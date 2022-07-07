package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.StirrupModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperBackWheel {


    BackWheelModel entityToModel(BackWheel backWheel);

    BackWheel ModelToEntity(BackWheelModel backWheelModel);


    List<BackWheelModel> entitiesToModels(List<BackWheel> backWheels);

    List<BackWheel> ModelToEntities(List<BackWheelModel> backWheelModels);




}
