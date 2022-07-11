package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Product;
import bikes.bdood.warehouse.mapper.MapperProduct;
import bikes.bdood.warehouse.repository.RepositoryProduct;
import bikes.bdood.warehouse.service.ServiceProduct;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceProductLmpl implements ServiceProduct {

    private final RepositoryProduct repositoryProduct;

    private final MapperProduct mapperProduct;

    public ServiceProductLmpl(RepositoryProduct repositoryProduct, MapperProduct mapperProduct) {
        this.repositoryProduct = repositoryProduct;
        this.mapperProduct = mapperProduct;
    }

    public List<Product> getData() {
        return mapperProduct.ModelsToEntities(mapperProduct.EntitiesToModels(repositoryProduct.findAll()));
    }

    public Product Create(Product product) {
        return repositoryProduct.save(mapperProduct.ModelToEntity(mapperProduct.EntityToModel(product)));
    }
}
