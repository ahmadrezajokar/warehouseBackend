package bikes.bdood.warehouse.service.lmpl;

import bikes.bdood.warehouse.entity.Roles;
import bikes.bdood.warehouse.mapper.MapperRole;
import bikes.bdood.warehouse.repository.RepositoryRole;
import bikes.bdood.warehouse.service.ServiceRoles;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceRoleLmpl implements ServiceRoles {

    private final RepositoryRole repositoryRole;
    private final MapperRole mapperrole;

    public ServiceRoleLmpl(RepositoryRole repositoryRole, MapperRole mapperrole) {
        this.repositoryRole = repositoryRole;
        this.mapperrole = mapperrole;
    }

    public List<Roles> getData() {
        return mapperrole.ModelsToEntities(mapperrole.EntitiesToModels(repositoryRole.findAll()));
    }

    public Roles create(Roles roles) {
        return repositoryRole.save(mapperrole.ModelToEntity(mapperrole.EntityToModel(roles)));
    }

    public Roles update(Long id, Roles roles) {
        Roles users1 = repositoryRole.findById(id).orElseThrow();
        users1.setName(roles.getName());
        return repositoryRole.save(users1);
    }

    @Override
    public void delete(Long id) {
        repositoryRole.deleteById(id);
    }


}
