package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperFrontWheel;
import bikes.bdood.warehouse.repository.RepositoryFrontWheel;
import bikes.bdood.warehouse.service.ServiceFrontWheel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceFrontWheelLmpl implements ServiceFrontWheel {

    private final RepositoryFrontWheel repositoryFrontWheel;

    private final MapperFrontWheel frontWheel;

    public ServiceFrontWheelLmpl(RepositoryFrontWheel repositoryFrontWheel, MapperFrontWheel frontWheel) {
        this.repositoryFrontWheel = repositoryFrontWheel;
        this.frontWheel = frontWheel;
    }

    public List<FrontWheel> getData() {
        return frontWheel.ModelsToEntities(frontWheel.EntitiesToModels(repositoryFrontWheel.findAll()));
    }

    public FrontWheel Create(FrontWheel front) {
        return repositoryFrontWheel.save(frontWheel.ModelToEntity(frontWheel.EntityToModel(front)));
    }
}
