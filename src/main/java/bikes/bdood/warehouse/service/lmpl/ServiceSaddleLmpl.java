package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.mapper.MapperSaddle;
import bikes.bdood.warehouse.repository.RepositorySaddle;
import bikes.bdood.warehouse.service.ServiceSaddle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceSaddleLmpl implements ServiceSaddle {

    private final RepositorySaddle repositorySaddle;

    private final MapperSaddle mapperSaddle;
    public ServiceSaddleLmpl(RepositorySaddle repositorySaddle, MapperSaddle mapperSaddle) {
        this.repositorySaddle = repositorySaddle;
        this.mapperSaddle = mapperSaddle;
    }

    public List<Saddle> getData() {
        return mapperSaddle.modelsToEntities(mapperSaddle.entitiesToModels(repositorySaddle.findAll()));
    }

    public Saddle Create(Saddle saddle) {
        return mapperSaddle.modelToEntity(mapperSaddle.entityToModel(repositorySaddle.save(saddle)));
    }
}
