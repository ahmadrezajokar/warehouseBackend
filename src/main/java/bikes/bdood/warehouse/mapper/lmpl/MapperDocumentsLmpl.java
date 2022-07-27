package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import bikes.bdood.warehouse.mapper.MapperBackWheel;
import bikes.bdood.warehouse.mapper.MapperDocuments;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.DocumentsModel;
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
public class MapperDocumentsLmpl implements MapperDocuments {

    @Override
    public DocumentsModel entityToModel(Documents documents) {
        if (documents == null){
            return null;
        }

        DocumentsModel documentsModel = new DocumentsModel();
        documentsModel.setId(documents.getId());
        documentsModel.setText(documents.getText());
        documentsModel.setCreate(documents.getCreate());
        documentsModel.setUpdate(documents.getUpdate());
        documentsModel.setUsers(documents.getUsers());
        return documentsModel;
    }

    @Override
    public Documents ModelToEntity(DocumentsModel documentsModel) {
        if (documentsModel == null){
            return null;
        }

        Documents documents = new Documents();
        documents.setId(documentsModel.getId());
        documents.setText(documentsModel.getText());
        documents.setCreate(documentsModel.getCreate());
        documents.setUpdate(documentsModel.getUpdate());
        documents.setUsers(documentsModel.getUsers());
        return documents;
    }

    @Override
    public List<DocumentsModel> entitiesToModels(List<Documents> documents) {
        if ( documents == null ) {
            return null;
        }

        List<DocumentsModel> list = new ArrayList<DocumentsModel>( documents.size() );
        for ( Documents num : documents ) {
            list.add( entityToModel( num ) );
        }

        return list;
    }

    @Override
    public List<Documents> ModelToEntities(List<DocumentsModel> documentsModels) {
        if ( documentsModels == null ) {
            return null;
        }

        List<Documents> list = new ArrayList<Documents>( documentsModels.size() );
        for ( DocumentsModel numBy : documentsModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
