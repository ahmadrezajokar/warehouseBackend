package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceCategory {

      List<Category> getData();
      Category Create(Category category);
}
