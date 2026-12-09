package state;

import model.Driver;
import model.Truck;

public class OnBase implements State{

    @Override
    public void startDriving(Truck truck) {
        truck.setStateObj(new OnRoute());
        truck.setState("on_route");
        System.out.println("Грузовик отправлен в рейс");

    }

    @Override
    public void changeDriver(Truck truck, Driver[] drivers) {
        // To do
    }

    @Override
    public void startRepair(Truck truck) {
        truck.setStateObj(new OnRepair());
        truck.setState("on_repair");
        System.out.println("Грузовик отправлен на ремонт");
    }
}
