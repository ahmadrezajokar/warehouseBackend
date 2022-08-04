package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.Documents;
import bikes.bdood.warehouse.mapper.MapperDocuments;
import bikes.bdood.warehouse.repository.RepositoryBackWheel;
import bikes.bdood.warehouse.repository.RepositoryDocuments;
import bikes.bdood.warehouse.service.ServiceDocuments;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceDocumentsLmpl implements ServiceDocuments {

    private final RepositoryDocuments repositoryDocuments;
    private final MapperDocuments mapperDocuments;

    public ServiceDocumentsLmpl(RepositoryDocuments repositoryDocuments, MapperDocuments mapperDocuments) {
        this.repositoryDocuments = repositoryDocuments;
        this.mapperDocuments = mapperDocuments;
    }

    public List<Documents> getData() {
        return mapperDocuments.ModelToEntities(mapperDocuments.entitiesToModels(repositoryDocuments.findAll()));
    }

    public Documents Create(Documents documents) {
        return mapperDocuments.ModelToEntity(mapperDocuments.entityToModel(repositoryDocuments.save(documents)));
    }

    public void delete(Long aLong) {
        repositoryDocuments.deleteById(aLong);
    }

    public Documents update(Long id, Documents documents) {
        Documents documents1 = repositoryDocuments.findById(id).orElseThrow();
        documents1.setText(documents.getText());
        documents1.setCreate(documents.getCreate());
        documents1.setUpdate(documents.getUpdate());
        documents1.setBikes(documents.getBikes());
        return repositoryDocuments.save(documents1);
    }
}
