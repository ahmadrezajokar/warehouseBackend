package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.repository.RepositoryBackWheel;
import bikes.bdood.warehouse.repository.RepositoryBody;
import bikes.bdood.warehouse.service.ServiceBackWheel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceBackWheelLmpl implements ServiceBackWheel {

    private final RepositoryBackWheel repositoryBackWheel;

    public ServiceBackWheelLmpl(RepositoryBackWheel repositoryBackWheel) {
        this.repositoryBackWheel = repositoryBackWheel;
    }

    public List<BackWheel> getData() {
        return repositoryBackWheel.findAll();
    }

    public BackWheel Create(BackWheel backWheel) {
        return repositoryBackWheel.save(backWheel);
    }
}
