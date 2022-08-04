package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Users;
import bikes.bdood.warehouse.mapper.MapperUser;
import bikes.bdood.warehouse.model.UserModel;
import org.springframework.stereotype.Component;

import javax.annotation.processing.Generated;
import java.util.ArrayList;
import java.util.List;


@Generated(
        value = "org.mapstruct.ap.MappingProcessor",
        date = "2021-03-11T19:21:44+0100",
        comments = "version: 1.4.2.Final, compiler: javac, environment: Java 13.0.2 (Oracle Corporation)"
)
@Component
public class MapperUserLmpl implements MapperUser {


    @Override
    public UserModel EntityToModel(Users userS) {
        if(userS == null){
            return null;
        }
        UserModel userModel = new UserModel();
        userModel.setId(userS.getId());
        userModel.setCodeMili(userS.getCodeMili());
        userModel.setName(userS.getName());
        userModel.setLastName(userS.getLastName());
        userModel.setPhone(userS.getPhone());
        userModel.setPassword(userS.getPassword());
        userModel.setIEMI(userS.getIEMI());
        userModel.setRoles(userS.getRoles());
        userModel.setBikes(userS.getBikes());
        userModel.setNumberSaveBikes(userS.getNumberSaveBikes());
        return userModel;
    }

    @Override
    public Users ModelToEntity(UserModel userModel) {
        if(userModel == null) {
            return null;
        }

        Users users = new Users();
        users.setId(userModel.getId());
        users.setCodeMili(userModel.getCodeMili());
        users.setName(userModel.getName());
        users.setLastName(userModel.getLastName());
        users.setPhone(userModel.getPhone());
        users.setPassword(userModel.getPassword());
        users.setIEMI(userModel.getIEMI());
        users.setRoles(userModel.getRoles());
        users.setBikes(userModel.getBikes());
        users.setNumberSaveBikes(userModel.getNumberSaveBikes());

        return users;

    }

    @Override
    public List<UserModel> EntitiesToModels(List<Users> usersList) {
        if ( usersList == null ) {
            return null;
        }

        List<UserModel> list = new ArrayList<UserModel>( usersList.size() );
        for ( Users Wm : usersList) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<Users> ModelsToEntities(List<UserModel> userModels) {
        if ( userModels == null ) {
            return null;
        }

        List<Users> list = new ArrayList<Users>( userModels.size() );
        for ( UserModel numBy : userModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
