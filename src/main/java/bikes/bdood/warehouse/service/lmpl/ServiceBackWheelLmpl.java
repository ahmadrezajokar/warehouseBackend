package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.mapper.MapperBackWheel;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.repository.RepositoryBackWheel;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import org.springframework.stereotype.Service;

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

    public void delete(Long aLong) {
        repositoryBackWheel.deleteById(aLong);
    }

    @Override
    public List<BackWheelModel> batchCreate(List<BackWheelModel> backWheels) {
        return mapperBackWheel.entitiesToModels(repositoryBackWheel.saveAll(mapperBackWheel.ModelToEntities(backWheels)));
    }

    public BackWheel update(Long id, BackWheel backWheel) {
        BackWheel backWheel1 = repositoryBackWheel.findById(id).orElseThrow();
        backWheel1.setCreate(backWheel.getCreate());
        backWheel1.setUpdate(backWheel.getUpdate());
        backWheel1.setBikes(backWheel.getBikes());
        backWheel1.setAnInt(backWheel.getAnInt());
        backWheel1.setName(backWheel.getName());
        return repositoryBackWheel.save(backWheel1);
    }
}
