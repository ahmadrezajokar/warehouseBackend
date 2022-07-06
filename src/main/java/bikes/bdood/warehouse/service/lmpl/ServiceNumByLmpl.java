package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperNumBy;
import bikes.bdood.warehouse.repository.RepositoryNumBy;
import bikes.bdood.warehouse.service.ServiceNumBy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceNumByLmpl implements ServiceNumBy {

    private final RepositoryNumBy repositoryNumBy;

    private final MapperNumBy mapperNumBy;

    public ServiceNumByLmpl(RepositoryNumBy repositoryNumBy, MapperNumBy mapperNumBy) {
        this.repositoryNumBy = repositoryNumBy;
        this.mapperNumBy = mapperNumBy;
    }

    public List<NumBy> getData() {
        return mapperNumBy.numByModelToNumBys(mapperNumBy.numByToNumByModels(repositoryNumBy.findAll()));
    }

    public NumBy Create(NumBy numBy) {
        return repositoryNumBy.save(mapperNumBy.numByModelToNumBy(mapperNumBy.numByToNumByModel(numBy)));
    }

}
