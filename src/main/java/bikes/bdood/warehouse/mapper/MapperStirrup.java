package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.model.StirrupModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperStirrup {


    StirrupModel entityToModel(Stirrup stirrup);

    Stirrup ModelToEntity(StirrupModel stirrupModel);


    List<StirrupModel> entitiesToModels(List<Stirrup> stirrups);

    List<Stirrup> ModelToEntities(List<StirrupModel> stirrupModels);




}
