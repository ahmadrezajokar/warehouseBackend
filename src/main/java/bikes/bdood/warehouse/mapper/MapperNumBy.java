package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.model.NumByModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperNumBy {


    NumByModel numByToNumByModel(NumBy numBy);

    NumBy numByModelToNumBy(NumByModel numByModel);


    List<NumByModel> numByToNumByModels(List<NumBy> numBy);

    List<NumBy> numByModelToNumBys(List<NumByModel> numByModel);




}
