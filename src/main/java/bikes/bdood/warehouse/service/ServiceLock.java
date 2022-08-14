package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.model.LockModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceLock {

      List<Lock> getData();
      Lock Create(Lock lock);

      @Transactional
      Lock update(Long id, Lock lock);

      void delete(Long id);

      List<LockModel> batchCreate(List<LockModel> lockModels);

}
