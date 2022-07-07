package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Stirrup;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceStirrup {

      List<Stirrup> getData();
      Stirrup Create(Stirrup stirrup);
}
