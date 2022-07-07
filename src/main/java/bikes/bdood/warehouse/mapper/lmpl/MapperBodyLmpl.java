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
        bodyModel.setBasketSpringwasher(body.isBasketSpringwasher());
        bodyModel.setBasketFlatWasher(body.isBasketFlatWasher());
        bodyModel.setForkedRailBullet(body.isForkedRailBullet());
        bodyModel.setBasketScrew(body.isBasketScrew());
        bodyModel.setPlugWasher(body.isPlugWasher());
        bodyModel.setWasherNutPlugInstallation(body.isWasherNutPlugInstallation());
        bodyModel.setWasherNutPlugInstallation(body.isWasherNutPlugInstallation());
        bodyModel.setRemoveFrontFork(body.isRemoveFrontFork());
        bodyModel.setRearFenderWithoutShade(body.isRearFenderWithoutShade());
        bodyModel.setShortTrunkFrameScrew(body.isShortTrunkFrameScrew());
        bodyModel.setFenderBolt(body.isFenderBolt());
        bodyModel.setFenderWasher(body.isFenderWasher());
        bodyModel.setRivet(body.isRivet());
        bodyModel.setRearFenderUpper(body.isRearFenderUpper());
        bodyModel.setRearFenderFlare(body.isRearFenderFlare());
        bodyModel.setRearFender(body.isRearFender());
        bodyModel.setWideChainFrameScrew(body.isWideChainFrameScrew());
        bodyModel.setFrameFlatWasher(body.isFrameFlatWasher());
        bodyModel.setChainFrameBolt(body.isChainFrameBolt());
        bodyModel.setAutomaticScrewTrunkFrame(body.isAutomaticScrewTrunkFrame());
        bodyModel.setLongTrunkFrameScrew(body.isLongTrunkFrameScrew());
        bodyModel.setShortTrunkFrameScrew(body.isShortTrunkFrameScrew());
        bodyModel.setUsers(body.getUsers());
        bodyModel.setCreate(body.getCreate());
        bodyModel.setUpdate(body.getUpdate());
        return bodyModel;
    }

    @Override
    public Body ModelToEntity(BodyModel bodyModel) {
        if(bodyModel == null){
            return null;
        }
        Body body = new Body();
        body.setId(bodyModel.getId());
        body.setBasketSpringwasher(bodyModel.isBasketSpringwasher());
        body.setBasketFlatWasher(bodyModel.isBasketFlatWasher());
        body.setForkedRailBullet(bodyModel.isForkedRailBullet());
        body.setBasketScrew(bodyModel.isBasketScrew());
        body.setPlugWasher(bodyModel.isPlugWasher());
        body.setWasherNutPlugInstallation(bodyModel.isWasherNutPlugInstallation());
        body.setWasherNutPlugInstallation(bodyModel.isWasherNutPlugInstallation());
        body.setRemoveFrontFork(bodyModel.isRemoveFrontFork());
        body.setRearFenderWithoutShade(bodyModel.isRearFenderWithoutShade());
        body.setShortTrunkFrameScrew(bodyModel.isShortTrunkFrameScrew());
        body.setFenderBolt(bodyModel.isFenderBolt());
        body.setFenderWasher(bodyModel.isFenderWasher());
        body.setRivet(bodyModel.isRivet());
        body.setRearFenderUpper(bodyModel.isRearFenderUpper());
        body.setRearFenderFlare(bodyModel.isRearFenderFlare());
        body.setRearFender(bodyModel.isRearFender());
        body.setWideChainFrameScrew(bodyModel.isWideChainFrameScrew());
        body.setFrameFlatWasher(bodyModel.isFrameFlatWasher());
        body.setChainFrameBolt(bodyModel.isChainFrameBolt());
        body.setAutomaticScrewTrunkFrame(bodyModel.isAutomaticScrewTrunkFrame());
        body.setLongTrunkFrameScrew(bodyModel.isLongTrunkFrameScrew());
        body.setShortTrunkFrameScrew(bodyModel.isShortTrunkFrameScrew());
        body.setUsers(bodyModel.getUsers());
        body.setCreate(bodyModel.getCreate());
        body.setUpdate(bodyModel.getUpdate());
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
