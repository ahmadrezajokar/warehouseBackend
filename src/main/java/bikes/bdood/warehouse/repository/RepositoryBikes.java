package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Bikes;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryBikes extends JpaRepository<Bikes,Long> {

}
