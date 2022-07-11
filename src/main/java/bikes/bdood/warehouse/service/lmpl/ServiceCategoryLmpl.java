package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.mapper.MapperCategory;
import bikes.bdood.warehouse.repository.RepositoryCategory;
import bikes.bdood.warehouse.repository.RepositoryProduct;
import bikes.bdood.warehouse.service.ServiceCategory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceCategoryLmpl implements ServiceCategory {

    private final RepositoryCategory repositoryCategory;

    private final MapperCategory mapperCategory;

    public ServiceCategoryLmpl(RepositoryCategory repositoryCategory, MapperCategory mapperCategory) {
        this.repositoryCategory = repositoryCategory;
        this.mapperCategory = mapperCategory;
    }

    public List<Category> getData() {
        return mapperCategory.ModelsToEntities(mapperCategory.EntitiesToModels(repositoryCategory.findAll()));
    }

    public Category Create(Category category) {
        return repositoryCategory.save(mapperCategory.ModelToEntity(mapperCategory.EntityToModel(category)));
    }
}
