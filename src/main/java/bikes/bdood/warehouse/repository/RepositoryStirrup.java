package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Stirrup;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryStirrup extends JpaRepository<Stirrup,Long> {

}
