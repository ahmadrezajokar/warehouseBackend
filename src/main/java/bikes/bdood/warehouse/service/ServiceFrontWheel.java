package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.model.FrontWheelModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceFrontWheel {

      List<FrontWheel> getData();
      FrontWheel Create(FrontWheel frontWheel);

      @Transactional
      FrontWheel update(Long id, FrontWheel frontWheel);

      void delete(Long id);

    List<FrontWheelModel> batchCreate(List<FrontWheelModel> frontWheelModels);


}
