package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.mapper.MapperStirrup;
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
}
