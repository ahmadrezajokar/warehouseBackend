package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.mapper.MapperStirrup;
import bikes.bdood.warehouse.model.SaddleModel;
import bikes.bdood.warehouse.model.StirrupModel;
import bikes.bdood.warehouse.repository.RepositoryStirrup;
import bikes.bdood.warehouse.service.ServiceStirrup;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceStirrupLmpl implements ServiceStirrup {

    private final RepositoryStirrup repositoryStirrup;

    private final MapperStirrup mapperStirrup;
    public ServiceStirrupLmpl(RepositoryStirrup repositoryStirrup, MapperStirrup mapperStirrup) {
        this.repositoryStirrup = repositoryStirrup;
        this.mapperStirrup = mapperStirrup;
    }

    public List<Stirrup> getData() {
        return mapperStirrup.ModelToEntities(mapperStirrup.entitiesToModels(repositoryStirrup.findAll()));
    }

    public Stirrup Create(Stirrup stirrup) {
        return mapperStirrup.ModelToEntity(mapperStirrup.entityToModel(repositoryStirrup.save(stirrup)));
    }

    public void delete(Long aLong) {
        repositoryStirrup.deleteById(aLong);
    }

    @Override
    public List<StirrupModel> batchCreate(List<StirrupModel> stirrupModels) {
        return mapperStirrup.entitiesToModels(repositoryStirrup.saveAll(mapperStirrup.ModelToEntities(stirrupModels)));
    }

    public Stirrup update(Long id, Stirrup stirrup) {
        Stirrup stirrup1 = repositoryStirrup.findById(id).orElseThrow();
        stirrup1.setCreate(stirrup.getCreate());
        stirrup1.setUpdate(stirrup.getUpdate());
        stirrup1.setBikes(stirrup.getBikes());
        stirrup1.setAnInt(stirrup.getAnInt());
        stirrup1.setName(stirrup.getName());
        return repositoryStirrup.save(stirrup1);
    }
}
