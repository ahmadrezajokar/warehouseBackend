package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.FrontWheel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceFrontWheel {

      List<FrontWheel> getData();
      FrontWheel Create(FrontWheel frontWheel);
}
