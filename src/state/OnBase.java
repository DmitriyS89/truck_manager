package state;

import exception.TruckException;
import model.Driver;
import model.Truck;

public class OnBase implements State{

    @Override
    public void startDriving(Truck truck) throws TruckException {
        if(!truck.getDriver().trim().isEmpty()) {
            truck.setStateObj(new OnRoute());
            truck.setState("on_route");
            System.out.println("Грузовик отправлен в рейс");
        } else {
            throw new TruckException("Нет водителя! Невозможно отправиться в рейс");
        }

    }

    @Override
    public void changeDriver(Truck truck, Driver[] drivers) throws TruckException {
        int freeDriverIndex = -1;
        for (int i = 0; i < drivers.length; i++) {
            if (drivers[i].getTruck() == null || drivers[i].getTruck().isEmpty()) {
                freeDriverIndex = i;
                break;
            }
        }
        if (freeDriverIndex < 0) {
            throw new TruckException("Нет свободных водителей");
        }

        for (Driver driver : drivers) {
            if(truck.getName().equals(driver.getTruck())) {
                driver.setTruck("");
                break;
            }
        }
        drivers[freeDriverIndex].setTruck(truck.getName());
        truck.setDriver(drivers[freeDriverIndex].getName());
        System.out.println("Новый водитель: " + truck.getDriver());
    }

    @Override
    public void startRepair(Truck truck) {
        truck.setStateObj(new OnRepair());
        truck.setState("on_repair");
        System.out.println("Грузовик отправлен на ремонт");
    }
}
