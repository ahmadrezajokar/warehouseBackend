package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.mapper.MapperBackWheel;
import bikes.bdood.warehouse.repository.RepositoryBackWheel;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceBackWheelLmpl implements ServiceBackWheel {

    private final RepositoryBackWheel repositoryBackWheel;
    private final MapperBackWheel mapperBackWheel;

    public ServiceBackWheelLmpl(RepositoryBackWheel repositoryBackWheel, MapperBackWheel mapperBackWheel) {
        this.repositoryBackWheel = repositoryBackWheel;
        this.mapperBackWheel = mapperBackWheel;
    }

    public List<BackWheel> getData() {
        return mapperBackWheel.ModelToEntities(mapperBackWheel.entitiesToModels(repositoryBackWheel.findAll()));
    }

    public BackWheel Create(BackWheel backWheel) {

        return mapperBackWheel.ModelToEntity(mapperBackWheel.entityToModel(repositoryBackWheel.save(backWheel)));
    }

}
