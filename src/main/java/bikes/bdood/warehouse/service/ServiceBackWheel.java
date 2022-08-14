package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.model.BackWheelModel;
import bikes.bdood.warehouse.model.BodyModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceBackWheel {

      List<BackWheel> getData();
      BackWheel Create(BackWheel backWheel);

      @Transactional
      BackWheel update(Long id, BackWheel backWheel);

      void delete(Long id);

      List<BackWheelModel> batchCreate(List<BackWheelModel> backWheelModels);
}
