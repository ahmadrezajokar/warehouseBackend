package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.mapper.MapperFrontWheel;
import bikes.bdood.warehouse.model.FrontWheelModel;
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

    public void delete(Long aLong) {
        repositoryFrontWheel.deleteById(aLong);
    }

    @Override
    public List<FrontWheelModel> batchCreate(List<FrontWheelModel> frontWheelModels) {
        return mapperFrontWheel.EntitiesToModels(repositoryFrontWheel.saveAll(mapperFrontWheel.ModelsToEntities(frontWheelModels)));
    }

    public FrontWheel update(Long id, FrontWheel frontWheel) {
        FrontWheel frontWheel1 = repositoryFrontWheel.findById(id).orElseThrow();
        frontWheel1.setCreate(frontWheel.getCreate());
        frontWheel1.setUpdate(frontWheel.getUpdate());
        frontWheel1.setBikes(frontWheel.getBikes());
        frontWheel1.setAnInt(frontWheel.getAnInt());
        frontWheel1.setName(frontWheel.getName());
        return repositoryFrontWheel.save(frontWheel1);
    }
}
