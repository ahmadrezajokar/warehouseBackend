package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import org.springframework.data.jpa.repository.JpaRepository;

@org.springframework.stereotype.Repository
public interface RepositoryDocuments extends JpaRepository<Documents,Long> {

}
