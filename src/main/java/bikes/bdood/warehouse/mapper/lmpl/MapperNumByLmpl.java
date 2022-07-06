package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperNumBy;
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
public class MapperNumByLmpl implements MapperNumBy {


    @Override
    public NumByModel numByToNumByModel(NumBy numBy) {
        if(numBy == null){
            return null;
        }
        NumByModel numByModel = new NumByModel();
        numByModel.setId(numBy.getId());
        numByModel.setCommands(numBy.getCommands());
        numByModel.setBodies(numBy.getBodies());
        numByModel.setBackWheels(numBy.getBackWheels());
        numByModel.setCreate(numBy.getCreate());
        numByModel.setLocks(numBy.getLocks());
        numByModel.setFrontWheels(numBy.getFrontWheels());
        numByModel.setUpdate(numBy.getUpdate());
        numByModel.setNumberBy(numBy.getNumberBy());
        return numByModel;
    }

    @Override
    public NumBy numByModelToNumBy(NumByModel numByModel) {
        if(numByModel == null){
            return null;
        }
        NumBy numBy = new NumBy();
        numBy.setId(numByModel.getId());
        numBy.setCommands(numByModel.getCommands());
        numBy.setBodies(numByModel.getBodies());
        numBy.setCreate(numByModel.getCreate());
        numBy.setBackWheels(numByModel.getBackWheels());
        numBy.setLocks(numByModel.getLocks());
        numBy.setFrontWheels(numByModel.getFrontWheels());
        numBy.setUpdate(numByModel.getUpdate());
        numBy.setNumberBy(numByModel.getNumberBy());
        return numBy;
    }

    @Override
    public List<NumByModel> numByToNumByModels(List<NumBy> numBy) {
        if ( numBy == null ) {
            return null;
        }

        List<NumByModel> list = new ArrayList<NumByModel>( numBy.size() );
        for ( NumBy num : numBy ) {
            list.add( numByToNumByModel( num ) );
        }

        return list;
    }

    @Override
    public List<NumBy> numByModelToNumBys(List<NumByModel> numByModel) {
        if ( numByModel == null ) {
            return null;
        }

        List<NumBy> list = new ArrayList<NumBy>( numByModel.size() );
        for ( NumByModel numBy : numByModel ) {
            list.add( numByModelToNumBy( numBy ) );
        }

        return list;
    }


}
