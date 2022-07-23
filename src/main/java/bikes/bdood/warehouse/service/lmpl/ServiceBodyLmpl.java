package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.mapper.MapperBody;
import bikes.bdood.warehouse.repository.RepositoryBody;
import bikes.bdood.warehouse.service.ServiceBody;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ServiceBodyLmpl implements ServiceBody {

    private final RepositoryBody repositoryBody;
    private final MapperBody mapperBody;

    public ServiceBodyLmpl(RepositoryBody repositoryBody, MapperBody mapperBody) {
        this.repositoryBody = repositoryBody;
        this.mapperBody = mapperBody;
    }

    public List<Body> getData() {
        return mapperBody.ModelsToEntities(mapperBody.EntitiesToModels(repositoryBody.findAll()));
    }

    public Body Create(Body body) {
        return repositoryBody.save(mapperBody.ModelToEntity(mapperBody.EntityToModel(body)));
    }

    @Override
    public List<Body> Creates(List<Body> bodies) {
        return mapperBody.ModelsToEntities(mapperBody.EntitiesToModels(repositoryBody.saveAll(bodies)));
    }

    @Override
    public List<Body> getBody(long id) {
        return mapperBody.ModelsToEntities(mapperBody.EntitiesToModels(repositoryBody.findAllByUsers(id)));
    }
}
