package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceProduct {

      List<Product> getData();
      Product Create(Product product);
}
