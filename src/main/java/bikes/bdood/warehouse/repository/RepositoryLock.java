package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Lock;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryLock extends JpaRepository<Lock,Long> {

}
