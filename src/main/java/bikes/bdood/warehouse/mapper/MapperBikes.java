package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.model.BilesModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperBikes {


    BilesModel numByToNumByModel(Bikes bikes);

    Bikes numByModelToNumBy(BilesModel bilesModel);


    List<BilesModel> numByToNumByModels(List<Bikes> bikes);

    List<Bikes> numByModelToNumBys(List<BilesModel> bilesModel);




}
