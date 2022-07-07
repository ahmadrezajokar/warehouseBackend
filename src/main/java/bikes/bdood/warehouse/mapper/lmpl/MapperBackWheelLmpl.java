package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperBackWheel;
import bikes.bdood.warehouse.mapper.MapperBody;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.BodyModel;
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
        backWheelModel.setRearBrakePadMounting(backWheel.isRearBrakePadMounting());
        backWheelModel.setRearBrakepadspring(backWheel.isRearBrakepadspring());
        backWheelModel.setRearBrakeLeverPin(backWheel.isRearBrakeLeverPin());
        backWheelModel.setRearBrakeLeverRetainingNut(backWheel.isRearBrakeLeverRetainingNut());
        backWheelModel.setRearBrakeLeverPin(backWheel.isRearBrakeLeverPin());
        backWheelModel.setRearWheelRim(backWheel.isRearWheelRim());
        backWheelModel.setRearWheelHubShaft(backWheel.isRearWheelHubShaft());
        backWheelModel.setRearBreatherNut(backWheel.isRearBreatherNut());
        backWheelModel.setVertebraBehindLeftBreatherVertebra(backWheel.isVertebraBehindLeftBreatherVertebra());
        backWheelModel.setVertebraBehindRightBreathingVertebra(backWheel.isVertebraBehindRightBreathingVertebra());
        backWheelModel.setRearSolar(backWheel.isRearSolar());
        backWheelModel.setChainTensioner(backWheel.isChainTensioner());
        backWheelModel.setRearWireHarness(backWheel.isRearWireHarness());
        backWheelModel.setChainAdjustmentScrew(backWheel.isChainAdjustmentScrew());
        backWheelModel.setHainAdjustmentNut(backWheel.isHainAdjustmentNut());
        backWheelModel.setRearBrakeNutWasher(backWheel.isRearBrakeNutWasher());
        backWheelModel.setRearBrakeReturnSpring(backWheel.isRearBrakeReturnSpring());
        backWheelModel.setRearWheelNut(backWheel.isRearWheelNut());
        backWheelModel.setBulkRearBrakeWireCover(backWheel.isBulkRearBrakeWireCover());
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
        wheelModel.setRearBrakePadMounting(backWheelModel.isRearBrakePadMounting());
        wheelModel.setRearBrakepadspring(backWheelModel.isRearBrakepadspring());
        wheelModel.setRearBrakeLeverPin(backWheelModel.isRearBrakeLeverPin());
        wheelModel.setRearBrakeLeverRetainingNut(backWheelModel.isRearBrakeLeverRetainingNut());
        wheelModel.setRearBrakeLeverPin(backWheelModel.isRearBrakeLeverPin());
        wheelModel.setRearWheelRim(backWheelModel.isRearWheelRim());
        wheelModel.setRearWheelHubShaft(backWheelModel.isRearWheelHubShaft());
        wheelModel.setRearBreatherNut(backWheelModel.isRearBreatherNut());
        wheelModel.setVertebraBehindLeftBreatherVertebra(backWheelModel.isVertebraBehindLeftBreatherVertebra());
        wheelModel.setVertebraBehindRightBreathingVertebra(backWheelModel.isVertebraBehindRightBreathingVertebra());
        wheelModel.setRearSolar(backWheelModel.isRearSolar());
        wheelModel.setChainTensioner(backWheelModel.isChainTensioner());
        wheelModel.setRearWireHarness(backWheelModel.isRearWireHarness());
        wheelModel.setChainAdjustmentScrew(backWheelModel.isChainAdjustmentScrew());
        wheelModel.setHainAdjustmentNut(backWheelModel.isHainAdjustmentNut());
        wheelModel.setRearBrakeNutWasher(backWheelModel.isRearBrakeNutWasher());
        wheelModel.setRearBrakeReturnSpring(backWheelModel.isRearBrakeReturnSpring());
        wheelModel.setRearWheelNut(backWheelModel.isRearWheelNut());
        wheelModel.setBulkRearBrakeWireCover(backWheelModel.isBulkRearBrakeWireCover());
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
