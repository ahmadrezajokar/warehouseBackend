package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Documents;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceDocuments {

      List<Documents> getData();
      Documents Create(Documents documents);
}
