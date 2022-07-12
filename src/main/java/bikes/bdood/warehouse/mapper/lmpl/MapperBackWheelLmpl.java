package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.mapper.MapperBackWheel;
import bikes.bdood.warehouse.model.BackWheelModel;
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
public class MapperBackWheelLmpl implements MapperBackWheel {

    @Override
    public BackWheelModel entityToModel(BackWheel backWheel) {
        if (backWheel == null){
            return null;
        }

        BackWheelModel backWheelModel = new BackWheelModel();
        backWheelModel.setId(backWheel.getId());
        backWheelModel.setCreate(backWheel.getCreate());
        backWheelModel.setUpdate(backWheel.getUpdate());
        backWheelModel.setUsers(backWheel.getUsers());
        backWheelModel.setABoolean(backWheel.getABoolean());
        backWheelModel.setName(backWheel.getName());
        backWheelModel.setBikesId(backWheel.getBikesId());
        return backWheelModel;
    }

    @Override
    public BackWheel ModelToEntity(BackWheelModel backWheelModel) {
        if (backWheelModel == null){
            return null;
        }

        BackWheel wheelModel = new BackWheel();
        wheelModel.setId(backWheelModel.getId());
        wheelModel.setCreate(backWheelModel.getCreate());
        wheelModel.setUpdate(backWheelModel.getUpdate());
        wheelModel.setUsers(backWheelModel.getUsers());
        wheelModel.setABoolean(backWheelModel.getABoolean());
        wheelModel.setName(backWheelModel.getName());
        wheelModel.setBikesId(backWheelModel.getBikesId());
        return wheelModel;
    }

    @Override
    public List<BackWheelModel> entitiesToModels(List<BackWheel> backWheels) {
        if ( backWheels == null ) {
            return null;
        }

        List<BackWheelModel> list = new ArrayList<BackWheelModel>( backWheels.size() );
        for ( BackWheel num : backWheels ) {
            list.add( entityToModel( num ) );
        }

        return list;
    }

    @Override
    public List<BackWheel> ModelToEntities(List<BackWheelModel> backWheelModels) {
        if ( backWheelModels == null ) {
            return null;
        }

        List<BackWheel> list = new ArrayList<BackWheel>( backWheelModels.size() );
        for ( BackWheelModel numBy : backWheelModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
