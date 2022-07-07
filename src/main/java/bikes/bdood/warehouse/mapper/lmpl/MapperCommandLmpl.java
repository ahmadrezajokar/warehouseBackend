package bikes.bdood.warehouse.mapper.lmpl;

import bikes.bdood.warehouse.entity.Command;
import bikes.bdood.warehouse.entity.FrontWheel;
import bikes.bdood.warehouse.entity.NumBy;
import bikes.bdood.warehouse.mapper.MapperCommand;
import bikes.bdood.warehouse.mapper.MapperNumBy;
import bikes.bdood.warehouse.model.CommandModel;
import bikes.bdood.warehouse.model.FrontWheelModel;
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
public class MapperCommandLmpl implements MapperCommand {


    @Override
    public CommandModel EntityToModel(Command command) {
        if(command == null){
            return null;
        }

        CommandModel commandModel = new CommandModel();
        commandModel.setId(command.getId());
        commandModel.setCommand(command.isCommand());
        commandModel.setCreate(command.getCreate());
        commandModel.setUpdate(command.getUpdate());
        commandModel.setUsers(command.getUsers());
        commandModel.setSteeringWheelSpacer(command.isSteeringWheelSpacer());
        commandModel.setSteeringWheelRetainingScrew(command.isSteeringWheelRetainingScrew());
        commandModel.setSteeringWheelHolder(command.isSteeringWheelHolder());
        commandModel.setCattyInstallationScrew(command.isCattyInstallationScrew());
        commandModel.setCathyPin(command.isCathyPin());
        commandModel.setCommandBarcodeRivet(command.isCommandBarcodeRivet());
        commandModel.setCommandBarCodeShield(command.isCommandBarCodeShield());
        commandModel.setOrderBarcode(command.isOrderBarcode());
        commandModel.setSteeringMechanism(command.isSteeringMechanism());
        commandModel.setAlarm(command.isAlarm());
        return commandModel;
    }

    @Override
    public Command ModelToEntity(CommandModel commandModel) {
        if(commandModel == null){
            return null;
        }

        Command command = new Command();
        command.setId(commandModel.getId());
        command.setCommand(commandModel.isCommand());
        command.setCreate(commandModel.getCreate());
        command.setUpdate(commandModel.getUpdate());
        command.setUsers(commandModel.getUsers());
        command.setSteeringWheelSpacer(commandModel.isSteeringWheelSpacer());
        command.setSteeringWheelRetainingScrew(commandModel.isSteeringWheelRetainingScrew());
        command.setSteeringWheelHolder(commandModel.isSteeringWheelHolder());
        command.setCattyInstallationScrew(commandModel.isCattyInstallationScrew());
        command.setCathyPin(commandModel.isCathyPin());
        command.setCommandBarcodeRivet(commandModel.isCommandBarcodeRivet());
        command.setCommandBarCodeShield(commandModel.isCommandBarCodeShield());
        command.setOrderBarcode(commandModel.isOrderBarcode());
        command.setSteeringMechanism(commandModel.isSteeringMechanism());
        command.setAlarm(commandModel.isAlarm());
        return command;
    }

    @Override
    public List<CommandModel> EntitiesToModels(List<Command> commands) {
        if ( commands == null ) {
            return null;
        }

        List<CommandModel> list = new ArrayList<CommandModel>( commands.size() );
        for ( Command Wm : commands ) {
            list.add( EntityToModel( Wm ) );
        }

        return list;
    }

    @Override
    public List<Command> ModelsToEntities(List<CommandModel> commandModels) {
        if ( commandModels == null ) {
            return null;
        }

        List<Command> list = new ArrayList<Command>( commandModels.size() );
        for ( CommandModel numBy : commandModels ) {
            list.add( ModelToEntity( numBy ) );
        }

        return list;
    }
}
