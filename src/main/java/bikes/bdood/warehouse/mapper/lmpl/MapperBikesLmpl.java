package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.mapper.MapperBikes;
import bikes.bdood.warehouse.model.BilesModel;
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
public class MapperBikesLmpl implements MapperBikes {


    @Override
    public BilesModel numByToNumByModel(Bikes bikes) {
        if(bikes == null){
            return null;
        }
        BilesModel bilesModel = new BilesModel();
        bilesModel.setId(bikes.getId());
        bilesModel.setChassisNumber(bikes.getChassisNumber());
        bilesModel.setCommands(bikes.getCommands());
        bilesModel.setBodies(bikes.getBodies());
        bilesModel.setBackWheels(bikes.getBackWheels());
        bilesModel.setCreate(bikes.getCreate());
        bilesModel.setLocks(bikes.getLocks());
        bilesModel.setFrontWheels(bikes.getFrontWheels());
        bilesModel.setUpdate(bikes.getUpdate());
        bilesModel.setNumberBikes(bikes.getNumberBikes());
        return bilesModel;
    }

    @Override
    public Bikes numByModelToNumBy(BilesModel bilesModel) {
        if(bilesModel == null){
            return null;
        }
        Bikes bikes = new Bikes();
        bikes.setId(bilesModel.getId());
        bikes.setChassisNumber(bilesModel.getChassisNumber());
        bikes.setCommands(bilesModel.getCommands());
        bikes.setBodies(bilesModel.getBodies());
        bikes.setCreate(bilesModel.getCreate());
        bikes.setBackWheels(bilesModel.getBackWheels());
        bikes.setLocks(bilesModel.getLocks());
        bikes.setFrontWheels(bilesModel.getFrontWheels());
        bikes.setUpdate(bilesModel.getUpdate());
        bikes.setNumberBikes(bilesModel.getNumberBikes());
        return bikes;
    }

    @Override
    public List<BilesModel> numByToNumByModels(List<Bikes> bikes) {
        if ( bikes == null ) {
            return null;
        }

        List<BilesModel> list = new ArrayList<BilesModel>( bikes.size() );
        for ( Bikes num : bikes) {
            list.add( numByToNumByModel( num ) );
        }

        return list;
    }

    @Override
    public List<Bikes> numByModelToNumBys(List<BilesModel> bilesModel) {
        if ( bilesModel == null ) {
            return null;
        }

        List<Bikes> list = new ArrayList<Bikes>( bilesModel.size() );
        for ( BilesModel numBy : bilesModel) {
            list.add( numByModelToNumBy( numBy ) );
        }

        return list;
    }


}
