package state;

import exception.TruckException;
import model.Driver;
import model.Truck;

public interface State {

    void startDriving(Truck truck) throws TruckException;
    void changeDriver(Truck truck, Driver[] drivers) throws TruckException;
    void startRepair(Truck truck) throws TruckException;
}
