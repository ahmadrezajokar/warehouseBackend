package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Body;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceBody {

      List<Body> getData();
      Body Create(Body body);

      List<Body> Creates(List<Body> bodies);

      List<Body> getBody(long id);
}
