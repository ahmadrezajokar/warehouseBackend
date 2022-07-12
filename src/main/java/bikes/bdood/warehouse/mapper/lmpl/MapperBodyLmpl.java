package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.mapper.MapperBody;
import bikes.bdood.warehouse.model.BodyModel;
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
public class MapperBodyLmpl implements MapperBody {


    @Override
    public BodyModel EntityToModel(Body body) {
        if(body == null){
            return null;
        }
        BodyModel bodyModel = new BodyModel();
        bodyModel.setId(body.getId());
        bodyModel.setCreate(body.getCreate());
        bodyModel.setUpdate(body.getUpdate());
        bodyModel.setUsers(body.getUsers());
        bodyModel.setABoolean(body.getABoolean());
        bodyModel.setName(body.getName());
        bodyModel.setBikesId(body.getBikesId());
        return bodyModel;
    }

    @Override
    public Body ModelToEntity(BodyModel bodyModel) {
        if(bodyModel == null){
            return null;
        }
        Body body = new Body();
        body.setId(bodyModel.getId());
        body.setCreate(bodyModel.getCreate());
        body.setUpdate(bodyModel.getUpdate());
        body.setUsers(bodyModel.getUsers());
        body.setABoolean(bodyModel.getABoolean());
        body.setName(bodyModel.getName());
        body.setBikesId(bodyModel.getBikesId());
        return body;
    }

    @Override
    public List<BodyModel> EntitiesToModels(List<Body> bodies) {
        if ( bodies == null ) {
            return null;
        }

        List<BodyModel> list = new ArrayList<BodyModel>( bodies.size() );
        for ( Body Wm : bodies ) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<Body> ModelsToEntities(List<BodyModel> bodyModels) {
        if ( bodyModels == null ) {
            return null;
        }

        List<Body> list = new ArrayList<Body>( bodyModels.size() );
        for ( BodyModel numBy : bodyModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
