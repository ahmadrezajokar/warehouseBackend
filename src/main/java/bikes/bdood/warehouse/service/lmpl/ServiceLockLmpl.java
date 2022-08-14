package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.mapper.MapperLock;
import bikes.bdood.warehouse.model.LockModel;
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
    public void delete(Long aLong) {
        repositoryLock.deleteById(aLong);
    }

    @Override
    public List<LockModel> batchCreate(List<LockModel> lockModels) {
        return mapperLock.entitiesToModels(repositoryLock.saveAll(mapperLock.ModelToEntities(lockModels)));
    }

    public Lock update(Long id, Lock Lock) {
        Lock lock1 = repositoryLock.findById(id).orElseThrow();
        lock1.setCreate(Lock.getCreate());
        lock1.setUpdate(Lock.getUpdate());
        lock1.setBikes(Lock.getBikes());
        lock1.setAnInt(Lock.getAnInt());
        lock1.setName(Lock.getName());
        return repositoryLock.save(lock1);
    }
}
