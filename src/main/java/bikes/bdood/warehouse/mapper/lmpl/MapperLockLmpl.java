package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Body;
import bikes.bdood.warehouse.entity.Lock;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperBody;
import bikes.bdood.warehouse.mapper.MapperLock;
import bikes.bdood.warehouse.model.BodyModel;
import bikes.bdood.warehouse.model.LockModel;
import bikes.bdood.warehouse.model.NumByModel;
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
        lockModel.setIronCapLock(lock.isIronCapLock());
        lockModel.setUsers(lock.getUsers());
        lockModel.setThreeHoleRightLockingTabRetainer(lock.isThreeHoleRightLockingTabRetainer());
        lockModel.setTwoHoleLeftLockTabRetainer(lock.isTwoHoleLeftLockTabRetainer());
        return lockModel;
    }

    @Override
    public Lock ModelToEntity(LockModel lockModel) {
        if(lockModel == null){
            return null;
        }
        Lock lock = new Lock();
        lock.setId(lockModel.getId());
        lock.setIronCapLock(lockModel.isIronCapLock());
        lock.setUsers(lockModel.getUsers());
        lock.setThreeHoleRightLockingTabRetainer(lockModel.isThreeHoleRightLockingTabRetainer());
        lock.setTwoHoleLeftLockTabRetainer(lockModel.isTwoHoleLeftLockTabRetainer());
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
