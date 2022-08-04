package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Bikes;
import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.entity.Users;
import bikes.bdood.warehouse.mapper.MapperUser;
import bikes.bdood.warehouse.repository.RepositoryBikes;
import bikes.bdood.warehouse.repository.RepositoryRole;
import bikes.bdood.warehouse.repository.RepositoryUser;
import bikes.bdood.warehouse.service.ServiceUsers;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ServiceUsersLmpl implements ServiceUsers {

    private final RepositoryUser repositoryUser;
    private final RepositoryRole repositoryRole;

    private final RepositoryBikes repositoryBikes;
    private final MapperUser mapperUser;


    public List<Users> getData() {
        return mapperUser.ModelsToEntities(mapperUser.EntitiesToModels(repositoryUser.findAll()));
    }

    public Users create(Users userS) {

        return repositoryUser.save(mapperUser.ModelToEntity(mapperUser.EntityToModel(userS)));
    }

    public void deleteUser(Long aLong) {
      repositoryUser.deleteById(aLong);
    }

    @Override
    public List<Users> getcodemili(String codemili) {
        return mapperUser.ModelsToEntities(mapperUser.EntitiesToModels(repositoryUser.findByCodeMili(codemili)));
    }


    public Users update(String codemili, Users users) {
        Users users1 = repositoryUser.findUsersByCodeMili(codemili);
        users1.setName(users.getName());
        users1.setLastName(users.getLastName());
        users1.setCodeMili(users.getCodeMili());
        users1.setPhone(users.getPhone());
        users1.setPassword(users.getPassword());
        users1.setIEMI(users.getIEMI());
        return repositoryUser.save(users1);
    }

    @Override
    public void addRoleToUsers(String codemili, String roleName) {
        Users users = repositoryUser.findByName(codemili);
        Roles roles = repositoryRole.findByName(roleName);
        users.getRoles().add(roles);
    }




}
