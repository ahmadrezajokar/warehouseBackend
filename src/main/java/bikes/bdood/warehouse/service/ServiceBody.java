package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.model.BodyModel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceBody {

      List<Body> getData();
      Body Create(Body body);

      List<BodyModel> batchCreate(List<BodyModel> bodyModels);

}
