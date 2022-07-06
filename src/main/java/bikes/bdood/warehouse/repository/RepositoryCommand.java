package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Command;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryCommand extends JpaRepository<Command,Long> {

}
