package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.mapper.MapperBikes;
import bikes.bdood.warehouse.model.BikesModel;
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
    public BikesModel numByToNumByModel(Bikes bikes) {
        if(bikes == null){
            return null;
        }
        BikesModel bikesModel = new BikesModel();
        bikesModel.setId(bikes.getId());
        bikesModel.setChassisNumber(bikes.getChassisNumber());
        bikesModel.setCommands(bikes.getCommands());
        bikesModel.setBodies(bikes.getBodies());
        bikesModel.setBackWheels(bikes.getBackWheels());
        bikesModel.setCreate(bikes.getCreate());
        bikesModel.setLocks(bikes.getLocks());
        bikesModel.setFrontWheels(bikes.getFrontWheels());
        bikesModel.setUsers(bikes.getUsers());
        bikesModel.setUpdate(bikes.getUpdate());
        bikesModel.setNumberBikes(bikes.getNumberBikes());
        return bikesModel;
    }

    @Override
    public Bikes numByModelToNumBy(BikesModel bikesModel) {
        if(bikesModel == null){
            return null;
        }
        Bikes bikes = new Bikes();
        bikes.setId(bikesModel.getId());
        bikes.setChassisNumber(bikesModel.getChassisNumber());
        bikes.setCommands(bikesModel.getCommands());
        bikes.setBodies(bikesModel.getBodies());
        bikes.setCreate(bikesModel.getCreate());
        bikes.setBackWheels(bikesModel.getBackWheels());
        bikes.setLocks(bikesModel.getLocks());
        bikes.setFrontWheels(bikesModel.getFrontWheels());
        bikes.setUsers(bikesModel.getUsers());
        bikes.setUpdate(bikesModel.getUpdate());
        bikes.setNumberBikes(bikesModel.getNumberBikes());
        return bikes;
    }

    @Override
    public List<BikesModel> numByToNumByModels(List<Bikes> bikes) {
        if ( bikes == null ) {
            return null;
        }

        List<BikesModel> list = new ArrayList<BikesModel>( bikes.size() );
        for ( Bikes num : bikes) {
            list.add( numByToNumByModel( num ) );
        }

        return list;
    }

    @Override
    public List<Bikes> numByModelToNumBys(List<BikesModel> bikesModel) {
        if ( bikesModel == null ) {
            return null;
        }

        List<Bikes> list = new ArrayList<Bikes>( bikesModel.size() );
        for ( BikesModel numBy : bikesModel) {
            list.add( numByModelToNumBy( numBy ) );
        }

        return list;
    }


}
