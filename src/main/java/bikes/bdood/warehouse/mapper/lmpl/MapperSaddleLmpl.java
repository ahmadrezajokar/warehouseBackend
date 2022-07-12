package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.mapper.MapperSaddle;
import bikes.bdood.warehouse.model.SaddleModel;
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
public class MapperSaddleLmpl implements MapperSaddle {


    @Override
    public SaddleModel entityToModel(Saddle saddle) {
        if (saddle == null){
            return null;
        }

        SaddleModel stirrupModel = new SaddleModel();
        stirrupModel.setId(saddle.getId());
        stirrupModel.setCreate(saddle.getCreate());
        stirrupModel.setUpdate(saddle.getUpdate());
        stirrupModel.setUsers(saddle.getUsers());
        stirrupModel.setABoolean(saddle.getABoolean());
        stirrupModel.setName(saddle.getName());
        stirrupModel.setBikesId(saddle.getBikesId());

        return null;
    }

    @Override
    public Saddle modelToEntity(SaddleModel saddleModel) {
        if (saddleModel == null){
            return null;
        }
        Saddle saddle = new Saddle();
        saddle.setId(saddleModel.getId());
        saddle.setCreate(saddleModel.getCreate());
        saddle.setUpdate(saddleModel.getUpdate());
        saddle.setUsers(saddleModel.getUsers());
        saddle.setABoolean(saddleModel.getABoolean());
        saddle.setName(saddleModel.getName());
        saddle.setBikesId(saddleModel.getBikesId());
        return null;
    }

    @Override
    public List<SaddleModel> entitiesToModels(List<Saddle> saddles) {
        if ( saddles == null ) {
            return null;
        }

        List<SaddleModel> list = new ArrayList<SaddleModel>( saddles.size() );
        for ( Saddle num : saddles ) {
            list.add( entityToModel( num ) );
        }

        return list;
    }

    @Override
    public List<Saddle> modelsToEntities(List<SaddleModel> saddleModels) {
        if ( saddleModels == null ) {
            return null;
        }

        List<Saddle> list = new ArrayList<Saddle>( saddleModels.size() );
        for ( SaddleModel numBy : saddleModels ) {
            list.add( modelToEntity( numBy ) );
        }

        return list;
    }
}
