package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.mapper.MapperBikes;
import bikes.bdood.warehouse.repository.RepositoryBikes;
import bikes.bdood.warehouse.service.ServiceBikes;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceBikesLmpl implements ServiceBikes {

    private final RepositoryBikes repositoryBikes;

    private final MapperBikes mapperBikes;

    public ServiceBikesLmpl(RepositoryBikes repositoryBikes, MapperBikes mapperBikes) {
        this.repositoryBikes = repositoryBikes;
        this.mapperBikes = mapperBikes;
    }

    public List<Bikes> getData() {
        return mapperBikes.numByModelToNumBys(mapperBikes.numByToNumByModels(repositoryBikes.findAll()));
    }

    public Bikes Create(Bikes bikes) {
        return repositoryBikes.save(mapperBikes.numByModelToNumBy(mapperBikes.numByToNumByModel(bikes)));
    }

}
