package bikes.bdood.warehouse.mapper;


import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.model.CategoryModel;

import java.util.List;

@org.mapstruct.Mapper(  componentModel = "spring")
public interface MapperCategory {


    CategoryModel EntityToModel(Category category);

    Category ModelToEntity (CategoryModel categoryModel);


    List<CategoryModel> EntitiesToModels(List<Category> categories);

    List<Category> ModelsToEntities(List<CategoryModel> categoryModels);




}
