package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.entity.Product;
import bikes.bdood.warehouse.mapper.MapperProduct;
import bikes.bdood.warehouse.model.CategoryModel;
import bikes.bdood.warehouse.model.ProductModel;
import org.springframework.stereotype.Component;

import javax.annotation.processing.Generated;
import java.util.ArrayList;
import java.util.List;


@Generated(
        value = "org.mapstruct.ap.MappingProcessor",
        date = "2021-03-11T19:21:44+0100",
        comments = "version: 1.4.2.Final, compiler: javac, environment: Java 13.0.2 (Oracle Corporation)"
)
@Component
public class MapperProductLmpl implements MapperProduct {


    @Override
    public ProductModel EntityToModel(Product product) {
        if(product == null){
            return null;
        }
        ProductModel productModel = new ProductModel();
        productModel.setId(product.getId());
        productModel.setCategories(product.getCategories());
        productModel.setABoolean(product.isABoolean());
        productModel.setName(product.getName());
        return productModel;
    }

    @Override
    public Product ModelToEntity(ProductModel  productModel) {
        if(productModel == null){
            return null;
        }
        Product product = new Product();
        product.setId(productModel.getId());
        product.setCategories(productModel.getCategories());
        product.setABoolean(productModel.isABoolean());
        product.setName(productModel.getName());
        return product;
    }

    @Override
    public List<ProductModel> EntitiesToModels(List<Product> products) {
        if ( products == null ) {
            return null;
        }

        List<ProductModel> list = new ArrayList<ProductModel>( products.size() );
        for ( Product product : products) {
            list.add( EntityToModel( product ) );
        }

        return list;
    }

    @Override
    public List<Product> ModelsToEntities(List<ProductModel> productModels) {
        if ( productModels == null ) {
            return null;
        }

        List<Product> list = new ArrayList<Product>( productModels.size() );
        for ( ProductModel model : productModels) {
            list.add( ModelToEntity( model ) );
        }

        return list;
    }
}
