package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Saddle;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceSaddle {

      List<Saddle> getData();
      Saddle Create(Saddle saddle);
}
