package bikes.bdood.warehouse.service;




import bikes.bdood.warehouse.entity.NumBy;

import java.beans.Transient;
import java.util.List;

@org.springframework.stereotype.Service
public interface ServiceNumBy {

      List<NumBy> getData();
      NumBy Create(NumBy numBy);
}
