package bikes.bdood.warehouse.repository;

import bikes.bdood.warehouse.entity.Body;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

@org.springframework.stereotype.Repository
public interface RepositoryBody extends JpaRepository<Body,Long> {

}
