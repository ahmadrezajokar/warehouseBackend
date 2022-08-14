package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.mapper.MapperBody;
import bikes.bdood.warehouse.model.BodyModel;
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
    public List<BodyModel> batchCreate(List<BodyModel> bodyModels) {
//        var entities = repositoryBody.saveAll(mapperBody.ModelsToEntities(bodyModels));
//        var map = mapperBody.EntitiesToModels(entities);
//        return map;
        return mapperBody.EntitiesToModels(repositoryBody.saveAll(mapperBody.ModelsToEntities(bodyModels)));
    }


    public void delete(Long aLong) {
        repositoryBody.deleteById(aLong);
    }

    public Body update(Long id, Body body) {
        Body body1 = repositoryBody.findById(id).orElseThrow();
        body1.setId(body.getId());
        body1.setCreate(body.getCreate());
        body1.setUpdate(body.getUpdate());
        body1.setBikes(body.getBikes());
        body1.setAnInt(body.getAnInt());
        body1.setName(body.getName());
        return repositoryBody.save(body1);
    }
}
