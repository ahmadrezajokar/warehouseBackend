package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.mapper.MapperRole;
import bikes.bdood.warehouse.model.RoleModel;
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
public class MapperRoleLmpl implements MapperRole {


    @Override
    public RoleModel EntityToModel(Roles roles) {
        if(roles == null){
            return null;
        }
        RoleModel roleModel = new RoleModel();
        roleModel.setName(roles.getName());
        return roleModel;
    }

    @Override
    public Roles ModelToEntity(RoleModel roleModel) {
        if(roleModel == null){
            return null;
        }
        Roles roles = new Roles();
        roles.setName(roleModel.getName());
        return roles;
    }

    @Override
    public List<RoleModel> EntitiesToModels(List<Roles> roles) {
        if ( roles == null ) {
            return null;
        }

        List<RoleModel> list = new ArrayList<RoleModel>( roles.size() );
        for ( Roles Wm : roles) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<Roles> ModelsToEntities(List<RoleModel> roleModels) {
        if ( roleModels == null ) {
            return null;
        }

        List<Roles> list = new ArrayList<Roles>( roleModels.size() );
        for ( RoleModel numBy : roleModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
