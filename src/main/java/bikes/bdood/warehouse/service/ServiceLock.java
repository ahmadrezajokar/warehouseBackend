package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Lock;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceLock {

      List<Lock> getData();
      Lock Create(Lock lock);
}
