package state;

import exception.TruckException;
import model.Driver;
import model.Truck;

import java.util.Random;

public class OnRepair implements State{
    @Override
    public void startDriving(Truck truck) {
        Random rnd = new Random();
        int rndInt = rnd.nextInt(2) + 1;

        if (rndInt < 2) {
            truck.setStateObj(new OnBase());
            truck.setState("on_base");
            System.out.println("Грузовик отправлен на базу");

        } else {
            truck.setStateObj(new OnRoute());
            truck.setState("on_route");
            System.out.println("Грузовик отправлен в рейс");

        }

    }

    @Override
    public void changeDriver(Truck truck, Driver[] drivers) throws TruckException {
        System.out.println("Невозможно сменить водителя");
        throw new TruckException("Невозможно сменить водителя");
    }

    @Override
    public void startRepair(Truck truck) throws TruckException {
        System.out.println("Грузовик уже в ремонте");
        throw new TruckException("Грузовик уже в ремонте");
    }
}
