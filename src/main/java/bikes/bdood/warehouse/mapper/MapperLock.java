package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.model.LockModel;
import bikes.bdood.warehouse.model.StirrupModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperLock {


    LockModel entityToModel(Lock lock);

    Lock ModelToEntity(LockModel lockModel);


    List<LockModel> entitiesToModels(List<Lock> locks);

    List<Lock> ModelToEntities(List<LockModel> lockModels);




}
