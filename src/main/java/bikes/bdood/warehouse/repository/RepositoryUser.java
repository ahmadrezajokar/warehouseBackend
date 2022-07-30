package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryUser extends JpaRepository<Users,Long> {
    Users findByCodeMili(String codemili);
}
