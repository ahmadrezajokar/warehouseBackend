package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Command;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ServiceCommand {

      List<Command> getData();
      Command Create(Command command);
}
