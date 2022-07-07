package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.model.SaddleModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperSaddle {


    SaddleModel entityToModel(Saddle saddle);

    Saddle modelToEntity(SaddleModel saddleModel);


    List<SaddleModel> entitiesToModels(List<Saddle> saddles);

    List<Saddle> modelsToEntities(List<SaddleModel> saddleModels);




}
