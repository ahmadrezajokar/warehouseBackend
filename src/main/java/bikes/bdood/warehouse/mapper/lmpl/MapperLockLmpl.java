package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.mapper.MapperLock;
import bikes.bdood.warehouse.model.LockModel;
import org.springframework.stereotype.Component;

import javax.annotation.processing.Generated;
import java.util.ArrayList;
import java.util.List;


@Generated(
        value = "org.mapstruct.ap.MappingProcessor",
        date = "2021-03-11T19:21:44+0100",
        comments = "version: 1.4.2.Final, compiler: javac, environment: Java 13.0.2 (Oracle Corporation)"
)
@Component
public class MapperLockLmpl implements MapperLock {


    @Override
    public LockModel entityToModel(Lock lock) {
        if(lock == null){
            return null;
        }

        LockModel lockModel = new LockModel();
        lockModel.setId(lock.getId());
        lockModel.setCreate(lock.getCreate());
        lockModel.setUpdate(lock.getUpdate());
        lockModel.setUsers(lock.getUsers());
        lockModel.setABoolean(lock.getABoolean());
        lockModel.setName(lock.getName());
        lockModel.setBikesId(lock.getBikesId());
        return lockModel;
    }

    @Override
    public Lock ModelToEntity(LockModel lockModel) {
        if(lockModel == null){
            return null;
        }
        Lock lock = new Lock();
        lock.setId(lockModel.getId());
        lock.setCreate(lockModel.getCreate());
        lock.setUpdate(lockModel.getUpdate());
        lock.setUsers(lockModel.getUsers());
        lock.setABoolean(lockModel.getABoolean());
        lock.setName(lockModel.getName());
        lock.setBikesId(lockModel.getBikesId());
        return lock;
    }

    @Override
    public List<LockModel> entitiesToModels(List<Lock> locks) {
        if ( locks == null ) {
            return null;
        }

        List<LockModel> list = new ArrayList<LockModel>( locks.size() );
        for ( Lock num : locks ) {
            list.add( entityToModel( num ) );
        }

        return list;
    }

    @Override
    public List<Lock> ModelToEntities(List<LockModel> lockModels) {
        if ( lockModels == null ) {
            return null;
        }

        List<Lock> list = new ArrayList<Lock>( lockModels.size() );
        for ( LockModel numBy : lockModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
