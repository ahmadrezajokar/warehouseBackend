package bikes.bdood.warehouse.service;





import bikes.bdood.warehouse.entity.Users;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public interface ServiceUsers {

      List<Users> getData();

      Users create(Users userS);

      @Transactional
      Users update(Long id, Users users);

      void addRoleToUsers(String codemile,String roleName);

      void deleteUser(Long id);

}
