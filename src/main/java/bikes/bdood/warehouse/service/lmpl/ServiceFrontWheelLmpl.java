package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.mapper.MapperFrontWheel;
import bikes.bdood.warehouse.repository.RepositoryFrontWheel;
import bikes.bdood.warehouse.service.ServiceFrontWheel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceFrontWheelLmpl implements ServiceFrontWheel {

    private final RepositoryFrontWheel repositoryFrontWheel;

    private final MapperFrontWheel mapperFrontWheel;

    public ServiceFrontWheelLmpl(RepositoryFrontWheel repositoryFrontWheel, MapperFrontWheel mapperFrontWheel) {
        this.repositoryFrontWheel = repositoryFrontWheel;
        this.mapperFrontWheel = mapperFrontWheel;
    }

    public List<FrontWheel> getData() {
        return mapperFrontWheel.ModelsToEntities(mapperFrontWheel.EntitiesToModels(repositoryFrontWheel.findAll()));
    }

    public FrontWheel Create(FrontWheel front) {
        return repositoryFrontWheel.save(mapperFrontWheel.ModelToEntity(mapperFrontWheel.EntityToModel(front)));
    }
}
