package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.entity.Users;
import bikes.bdood.warehouse.mapper.MapperBikes;
import bikes.bdood.warehouse.repository.RepositoryBikes;
import bikes.bdood.warehouse.repository.RepositoryUser;
import bikes.bdood.warehouse.service.ServiceBikes;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceBikesLmpl implements ServiceBikes {

    private final RepositoryBikes repositoryBikes;

    private final RepositoryUser repositoryUser;

    private final MapperBikes mapperBikes;

    public ServiceBikesLmpl(RepositoryBikes repositoryBikes, RepositoryUser repositoryUser, MapperBikes mapperBikes) {
        this.repositoryBikes = repositoryBikes;
        this.repositoryUser = repositoryUser;
        this.mapperBikes = mapperBikes;
    }

    public List<Bikes> getData() {
        return mapperBikes.numByModelToNumBys(mapperBikes.numByToNumByModels(repositoryBikes.findAll()));
    }

    public Bikes Create(Bikes bikes) {
        return repositoryBikes.save(mapperBikes.numByModelToNumBy(mapperBikes.numByToNumByModel(bikes)));
    }

    public void deleteUser(Long aLong) {
        repositoryBikes.deleteById(aLong);
    }

    public Bikes update(Long id, Bikes bikes) {
        Bikes bikes1 = repositoryBikes.findById(id).orElseThrow();
        bikes1.setChassisNumber(bikes.getChassisNumber());
        bikes1.setCommands(bikes.getCommands());
        bikes1.setBodies(bikes.getBodies());
        bikes1.setCreate(bikes.getCreate());
        bikes1.setBackWheels(bikes.getBackWheels());
        bikes1.setLocks(bikes.getLocks());
        bikes1.setFrontWheels(bikes.getFrontWheels());
        bikes1.setUsers(bikes.getUsers());
        bikes1.setUpdate(bikes.getUpdate());
        bikes1.setNumberBikes(bikes.getNumberBikes());
        return repositoryBikes.save(bikes1);
    }


}
