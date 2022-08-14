package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Saddle;
import bikes.bdood.warehouse.model.SaddleModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceSaddle {

      List<Saddle> getData();
      Saddle Create(Saddle saddle);

      @Transactional
      Saddle update(Long id, Saddle saddle);

      void delete(Long id);

    List<SaddleModel> batchCreate(List<SaddleModel> saddleModels);

}
