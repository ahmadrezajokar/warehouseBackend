package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Body;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryBody extends JpaRepository<Body,Long> {

}
