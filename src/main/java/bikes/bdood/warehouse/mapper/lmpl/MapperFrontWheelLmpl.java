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
        frontWheelModel.setUsers(frontWheel.getUsers());
        frontWheelModel.setCreate(frontWheel.getCreate());
        frontWheelModel.setUpdate(frontWheel.getUpdate());
        frontWheelModel.setGearCable(frontWheel.isGearCable());
        frontWheelModel.setFront_Brake(frontWheel.isFront_Brake());
        frontWheelModel.setMountingBolt(frontWheel.isMountingBolt());
        frontWheelModel.setFrontFender(frontWheel.isFrontFender());
        frontWheelModel.setFlatWasher(frontWheel.isFlatWasher());
        frontWheelModel.setFrontWheel(frontWheel.isFrontWheel());
        frontWheelModel.setBarbedWasher(frontWheel.isBarbedWasher());
        frontWheelModel.setFrontWheelNut(frontWheel.isFrontWheelNut());
        frontWheelModel.setBreathingNut2(frontWheel.isBreathingNut2());
        frontWheelModel.setBreathingNut1(frontWheel.isBreathingNut1());
        frontWheelModel.setFrontRearWheelBearings(frontWheel.isFrontRearWheelBearings());
        frontWheelModel.setFrontWheelHubShaft(frontWheel.isFrontWheelHubShaft());
        frontWheelModel.setThousandSpikesFrontBrake(frontWheel.isThousandSpikesFrontBrake());
        frontWheelModel.setFrontBrakeLeverAdjustmentScrew(frontWheel.isFrontBrakeLeverAdjustmentScrew());
        frontWheelModel.setFrontBrakeLever(frontWheel.isFrontBrakeLever());
        frontWheelModel.setFrontBrakePadSpring(frontWheel.isFrontBrakePadSpring());
        frontWheelModel.setBrakePad(frontWheel.isBrakePad());
        frontWheelModel.setFrontRimDoor(frontWheel.isFrontRimDoor());
        return frontWheelModel;
    }

    @Override
    public FrontWheel ModelToEntity(FrontWheelModel frontWheelModel) {
        if(frontWheelModel == null){
            return null;
        }

        FrontWheel frontWheel = new FrontWheel();
        frontWheel.setId(frontWheelModel.getId());
        frontWheel.setUsers(frontWheelModel.getUsers());
        frontWheel.setCreate(frontWheelModel.getCreate());
        frontWheel.setUpdate(frontWheelModel.getUpdate());
        frontWheel.setGearCable(frontWheelModel.isGearCable());
        frontWheel.setFront_Brake(frontWheelModel.isFront_Brake());
        frontWheel.setMountingBolt(frontWheelModel.isMountingBolt());
        frontWheel.setFrontFender(frontWheelModel.isFrontFender());
        frontWheel.setFlatWasher(frontWheelModel.isFlatWasher());
        frontWheel.setFrontWheel(frontWheelModel.isFrontWheel());
        frontWheel.setBarbedWasher(frontWheelModel.isBarbedWasher());
        frontWheel.setFrontWheelNut(frontWheelModel.isFrontWheelNut());
        frontWheel.setBreathingNut2(frontWheelModel.isBreathingNut2());
        frontWheel.setBreathingNut1(frontWheelModel.isBreathingNut1());
        frontWheel.setFrontRearWheelBearings(frontWheelModel.isFrontRearWheelBearings());
        frontWheel.setFrontWheelHubShaft(frontWheelModel.isFrontWheelHubShaft());
        frontWheel.setThousandSpikesFrontBrake(frontWheelModel.isThousandSpikesFrontBrake());
        frontWheel.setFrontBrakeLeverAdjustmentScrew(frontWheelModel.isFrontBrakeLeverAdjustmentScrew());
        frontWheel.setFrontBrakeLever(frontWheelModel.isFrontBrakeLever());
        frontWheel.setFrontBrakePadSpring(frontWheelModel.isFrontBrakePadSpring());
        frontWheel.setBrakePad(frontWheelModel.isBrakePad());
        frontWheel.setFrontRimDoor(frontWheelModel.isFrontRimDoor());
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
