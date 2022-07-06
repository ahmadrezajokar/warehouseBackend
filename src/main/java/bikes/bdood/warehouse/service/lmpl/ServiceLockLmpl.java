package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.repository.RepositoryLock;
import bikes.bdood.warehouse.service.ServiceLock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceLockLmpl implements ServiceLock {

    private final RepositoryLock repositoryLock;

    public ServiceLockLmpl(RepositoryLock repositoryLock) {
        this.repositoryLock = repositoryLock;
    }

    public List<Lock> getData() {
        return repositoryLock.findAll();
    }

    public Lock Create(Lock lock) {
        return repositoryLock.save(lock);
    }
}
