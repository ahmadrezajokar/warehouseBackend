package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.mapper.MapperFrontWheel;
import bikes.bdood.warehouse.model.FrontWheelModel;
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
public class MapperFrontWheelLmpl implements MapperFrontWheel {


    @Override
    public FrontWheelModel EntityToModel(FrontWheel frontWheel) {
        if(frontWheel == null){
            return null;
        }

        FrontWheelModel frontWheelModel = new FrontWheelModel();
        frontWheelModel.setId(frontWheel.getId());
        frontWheelModel.setCreate(frontWheel.getCreate());
        frontWheelModel.setUpdate(frontWheel.getUpdate());
        frontWheelModel.setUsers(frontWheel.getUsers());
        frontWheelModel.setABoolean(frontWheel.getABoolean());
        frontWheelModel.setName(frontWheel.getName());
        frontWheelModel.setBikesId(frontWheel.getBikesId());
        return frontWheelModel;
    }

    @Override
    public FrontWheel ModelToEntity(FrontWheelModel frontWheelModel) {
        if(frontWheelModel == null){
            return null;
        }

        FrontWheel frontWheel = new FrontWheel();
        frontWheel.setId(frontWheelModel.getId());
        frontWheel.setCreate(frontWheelModel.getCreate());
        frontWheel.setUpdate(frontWheelModel.getUpdate());
        frontWheel.setUsers(frontWheelModel.getUsers());
        frontWheel.setABoolean(frontWheelModel.getABoolean());
        frontWheel.setName(frontWheelModel.getName());
        frontWheel.setBikesId(frontWheelModel.getBikesId());
        return frontWheel;
    }

    @Override
    public List<FrontWheelModel> EntitiesToModels(List<FrontWheel> frontWheels) {
        if ( frontWheels == null ) {
            return null;
        }

        List<FrontWheelModel> list = new ArrayList<FrontWheelModel>( frontWheels.size() );
        for ( FrontWheel Wm : frontWheels ) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<FrontWheel> ModelsToEntities(List<FrontWheelModel> frontWheelModels) {
        if ( frontWheelModels == null ) {
            return null;
        }

        List<FrontWheel> list = new ArrayList<FrontWheel>( frontWheelModels.size() );
        for ( FrontWheelModel numBy : frontWheelModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
