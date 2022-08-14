package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Stirrup;
import bikes.bdood.warehouse.model.StirrupModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceStirrup {

      List<Stirrup> getData();
      Stirrup Create(Stirrup stirrup);

      @Transactional
      Stirrup update(Long id, Stirrup stirrup);

      void delete(Long id);

    List<StirrupModel> batchCreate(List<StirrupModel> stirrupModels);

}
