package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.Bikes;

import java.util.List;

@org.springframework.stereotype.Service
public interface ServiceBikes {

      List<Bikes> getData();
      Bikes Create(Bikes bikes);



}
