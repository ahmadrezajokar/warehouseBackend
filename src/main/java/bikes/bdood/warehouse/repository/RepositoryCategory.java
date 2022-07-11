package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Category;
import bikes.bdood.warehouse.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryCategory extends JpaRepository<Category,Long> {

}
