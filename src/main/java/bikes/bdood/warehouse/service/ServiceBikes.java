package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.Bikes;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
public interface ServiceBikes {

      List<Bikes> getData();
      Bikes Create(Bikes bikes);


      @Transactional
      Bikes update(Long id, Bikes bikes);

      void deleteUser(Long id);

   //   @Query("from Bikes a where Users.id = :user_id")
   List<Bikes> findByNumberBikes(Long id);
}
