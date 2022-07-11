package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.mapper.MapperCategory;
import bikes.bdood.warehouse.model.CategoryModel;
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
public class MapperCategoryLmpl implements MapperCategory {


    @Override
    public CategoryModel EntityToModel(Category category) {
        if(category == null){
            return null;
        }
        CategoryModel categortModel = new CategoryModel();
        categortModel.setId(category.getId());
        categortModel.setName(category.getName());
        categortModel.setProducts(category.getProducts());
        return categortModel;
    }

    @Override
    public Category ModelToEntity(CategoryModel categoryModel) {
        if(categoryModel == null){
            return null;
        }
        Category category = new Category();
        category.setId(categoryModel.getId());
        category.setName(categoryModel.getName());
        category.setProducts(categoryModel.getProducts());
        return category;
    }

    @Override
    public List<CategoryModel> EntitiesToModels(List<Category> categories) {
        if ( categories == null ) {
            return null;
        }

        List<CategoryModel> list = new ArrayList<CategoryModel>( categories.size() );
        for ( Category Wm : categories) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<Category> ModelsToEntities(List<CategoryModel> categoryModels) {
        if ( categoryModels == null ) {
            return null;
        }

        List<Category> list = new ArrayList<Category>( categoryModels.size() );
        for ( CategoryModel categoryModel : categoryModels ) {
            list.add( ModelToEntity( categoryModel ) );
        }

        return list;
    }
}
