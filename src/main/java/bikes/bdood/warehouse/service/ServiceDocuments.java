package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceDocuments {

      List<Documents> getData();
      Documents Create(Documents documents);

      @Transactional
      Documents update(Long id, Documents documents);

      void delete(Long id);
}
