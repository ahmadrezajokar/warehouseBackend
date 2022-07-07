package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.mapper.MapperLock;
import bikes.bdood.warehouse.repository.RepositoryLock;
import bikes.bdood.warehouse.service.ServiceLock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceLockLmpl implements ServiceLock {

    private final RepositoryLock repositoryLock;
    private final MapperLock mapperLock;

    public ServiceLockLmpl(RepositoryLock repositoryLock, MapperLock mapperLock) {
        this.repositoryLock = repositoryLock;
        this.mapperLock = mapperLock;
    }

    public List<Lock> getData() {
        return mapperLock.ModelToEntities(mapperLock.entitiesToModels(repositoryLock.findAll()));
    }

    public Lock Create(Lock lock) {
        return mapperLock.ModelToEntity(mapperLock.entityToModel(repositoryLock.save(lock)));
    }
}
