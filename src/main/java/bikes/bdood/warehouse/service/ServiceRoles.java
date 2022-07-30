package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Roles;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceRoles {

      List<Roles> getData();

      Roles create(Roles roles);

      @Transactional
      Roles update(Long id, Roles roles);

      void delete(Long id);
}
