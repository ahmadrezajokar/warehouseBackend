package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperCommand;
import bikes.bdood.warehouse.mapper.MapperFrontWheel;
import bikes.bdood.warehouse.model.CommandModel;
import bikes.bdood.warehouse.model.FrontWheelModel;
import bikes.bdood.warehouse.model.NumByModel;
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
        frontWheelModel.setUpperFrontFenderBase(frontWheel.isUpperFrontFenderBase());
        frontWheelModel.setFrontBrakeReturnSpring(frontWheel.isFrontBrakeReturnSpring());
        frontWheelModel.setFrontBrakeWirePin(frontWheel.isFrontBrakeWirePin());
        frontWheelModel.setUsers(frontWheel.getUsers());
        frontWheelModel.setFrontBrakeReturnSpringCover(frontWheel.isFrontBrakeReturnSpringCover());
        return frontWheelModel;
    }

    @Override
    public FrontWheel ModelToEntity(FrontWheelModel frontWheelModel) {
        if(frontWheelModel == null){
            return null;
        }
        FrontWheel frontWheel = new FrontWheel();
        frontWheel.setId(frontWheelModel.getId());
        frontWheel.setFrontBrakeReturnSpring(frontWheelModel.isFrontBrakeReturnSpring());
        frontWheel.setFrontBrakeWirePin(frontWheelModel.isFrontBrakeWirePin());
        frontWheel.setUsers(frontWheelModel.getUsers());
        frontWheel.setUpperFrontFenderBase(frontWheelModel.isUpperFrontFenderBase());
        frontWheel.setFrontBrakeReturnSpringCover(frontWheelModel.isFrontBrakeReturnSpringCover());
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
