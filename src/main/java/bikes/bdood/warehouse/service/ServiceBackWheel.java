package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.BackWheel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceBackWheel {

      List<BackWheel> getData();
      BackWheel Create(BackWheel backWheel);
}
