package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Roles;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryRole extends JpaRepository<Roles,Long> {
    Roles findByName (String name);
}
