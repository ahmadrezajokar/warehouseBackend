package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.model.BikesModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperBikes {


    BikesModel numByToNumByModel(Bikes bikes);

    Bikes numByModelToNumBy(BikesModel bikesModel);


    List<BikesModel> numByToNumByModels(List<Bikes> bikes);

    List<Bikes> numByModelToNumBys(List<BikesModel> bikesModel);




}
