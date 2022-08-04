package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@org.springframework.stereotype.Repository
public interface RepositoryUser extends JpaRepository<Users,Long> {
    Users findByName(String codemili);
    List<Users> findByCodeMili(String codemili);

    Users findUsersByCodeMili (String codeMili);

}
