package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.model.RoleModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperRole {

    RoleModel EntityToModel(Roles roles);

    Roles ModelToEntity (RoleModel roleModel);

    List<RoleModel> EntitiesToModels(List<Roles> rolesList);

    List<Roles> ModelsToEntities(List<RoleModel> roleModels);

}
