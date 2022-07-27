package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.DocumentsModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperDocuments {


    DocumentsModel entityToModel(Documents documents);

    Documents ModelToEntity(DocumentsModel documentsModel);


    List<DocumentsModel> entitiesToModels(List<Documents> documents);

    List<Documents> ModelToEntities(List<DocumentsModel> documentsModels);




}
