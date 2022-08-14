package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@org.springframework.stereotype.Repository
public interface RepositoryBikes extends JpaRepository<Bikes,Long> {

    Bikes findByChassisNumber (String chassisNumber);

    Bikes findByBodies (String bodies);
    List<Bikes> findByNumberBikes (Long id);

}
