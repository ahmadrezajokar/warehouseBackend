package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.BackWheel;
import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.model.CommandModel;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceCommand {

      List<Command> getData();
      Command Create(Command command);

      @Transactional
      Command update(Long id, Command command);

      void delete(Long id);

    List<CommandModel> batchCreate(List<CommandModel> backWheels);
}
