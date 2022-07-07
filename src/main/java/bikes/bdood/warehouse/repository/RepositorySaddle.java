package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Saddle;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositorySaddle extends JpaRepository<Saddle,Long> {

}
