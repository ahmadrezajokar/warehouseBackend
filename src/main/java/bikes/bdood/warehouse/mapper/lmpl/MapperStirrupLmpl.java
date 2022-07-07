package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.mapper.MapperStirrup;
import bikes.bdood.warehouse.model.StirrupModel;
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
public class MapperStirrupLmpl implements MapperStirrup {


    @Override
    public StirrupModel entityToModel(Stirrup stirrup) {
        if (stirrup == null){
            return null;
        }
        StirrupModel stirrupModel = new StirrupModel();
        stirrupModel.setId(stirrup.getId());
        stirrupModel.setCreate(stirrup.getCreate());
        stirrupModel.setUpdate(stirrup.getUpdate());
        stirrupModel.setLeftStirrupClaw(stirrup.isLeftStirrupClaw());
        stirrupModel.setRightStirrupToe(stirrup.isRightStirrupToe());
        stirrupModel.setBigBowl(stirrup.isBigBowl());
        stirrupModel.setRailShot(stirrup.isRailShot());
        stirrupModel.setRingNut(stirrup.isRingNut());
        stirrupModel.setSpindleShaftBarbedWasher(stirrup.isSpindleShaftBarbedWasher());
        stirrupModel.setTwoChakBulletBowlNut(stirrup.isTwoChakBulletBowlNut());
        stirrupModel.setUsers(stirrup.getUsers());
        return stirrupModel;
    }

    @Override
    public Stirrup ModelToEntity(StirrupModel stirrupModel) {
        if (stirrupModel == null){
            return null;
        }
        Stirrup stirrup = new Stirrup();
        stirrup.setId(stirrupModel.getId());
        stirrup.setCreate(stirrupModel.getCreate());
        stirrup.setUpdate(stirrupModel.getUpdate());
        stirrup.setLeftStirrupClaw(stirrupModel.isLeftStirrupClaw());
        stirrup.setRightStirrupToe(stirrupModel.isRightStirrupToe());
        stirrup.setBigBowl(stirrupModel.isBigBowl());
        stirrup.setRailShot(stirrupModel.isRailShot());
        stirrup.setRingNut(stirrupModel.isRingNut());
        stirrup.setSpindleShaftBarbedWasher(stirrupModel.isSpindleShaftBarbedWasher());
        stirrup.setTwoChakBulletBowlNut(stirrupModel.isTwoChakBulletBowlNut());
        stirrup.setUsers(stirrupModel.getUsers());
        return stirrup;
    }

    @Override
    public List<StirrupModel> entitiesToModels(List<Stirrup> stirrups) {
        if ( stirrups == null ) {
            return null;
        }

        List<StirrupModel> list = new ArrayList<StirrupModel>( stirrups.size() );
        for ( Stirrup num : stirrups ) {
            list.add( entityToModel( num ) );
        }

        return list;
    }

    @Override
    public List<Stirrup> ModelToEntities(List<StirrupModel> stirrupModels) {
        if ( stirrupModels == null ) {
            return null;
        }

        List<Stirrup> list = new ArrayList<Stirrup>( stirrupModels.size() );
        for ( StirrupModel numBy : stirrupModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
