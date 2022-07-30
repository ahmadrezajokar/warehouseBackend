package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Users;
import bikes.bdood.warehouse.model.UserModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperUser {

    UserModel EntityToModel(Users userS);

    Users ModelToEntity (UserModel userModel);

    List<UserModel> EntitiesToModels(List<Users> usersList);

    List<Users> ModelsToEntities(List<UserModel> userModels);

}
