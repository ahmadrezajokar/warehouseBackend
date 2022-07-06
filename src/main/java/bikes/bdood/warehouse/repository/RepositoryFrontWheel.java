package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.entity.NumBy;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryFrontWheel extends JpaRepository<FrontWheel,Long> {

}
