package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.mapper.MapperSaddle;
import bikes.bdood.warehouse.model.SaddleModel;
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

    public void delete(Long aLong) {
        repositorySaddle.deleteById(aLong);
    }

    @Override
    public List<SaddleModel> batchCreate(List<SaddleModel> saddleModels) {
        return mapperSaddle.entitiesToModels(repositorySaddle.saveAll(mapperSaddle.modelsToEntities(saddleModels)));
    }

    public Saddle update(Long id, Saddle saddle) {
        Saddle saddle1 = repositorySaddle.findById(id).orElseThrow();
        saddle1.setCreate(saddle.getCreate());
        saddle1.setUpdate(saddle.getUpdate());
        saddle1.setBikes(saddle.getBikes());
        saddle1.setAnInt(saddle.getAnInt());
        saddle1.setName(saddle.getName());
        return repositorySaddle.save(saddle1);
    }
}
