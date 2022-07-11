package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.entity.Product;
import bikes.bdood.warehouse.model.CategoryModel;
import bikes.bdood.warehouse.model.ProductModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperProduct {


    ProductModel EntityToModel(Product product);

    Product ModelToEntity (ProductModel productModel);


    List<ProductModel> EntitiesToModels(List<Product> products);

    List<Product> ModelsToEntities(List<ProductModel> productModels);




}
