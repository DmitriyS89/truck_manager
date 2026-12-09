package state;

import exception.TruckException;
import model.Driver;
import model.Truck;

import java.util.Random;

public enum StateEnum {

    ON_BASE() {

        public void startDriving(Truck truck) throws TruckException {
            if(!truck.getDriver().trim().isEmpty()) {
                truck.setStateObj(new OnRoute());
                truck.setState("on_route");
                System.out.println("Грузовик отправлен в рейс");
            } else {
                throw new TruckException("Нет водителя! Невозможно отправиться в рейс");
            }

        }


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


        public void startRepair(Truck truck) {
            truck.setStateObj(new OnRepair());
            truck.setState("on_repair");
            System.out.println("Грузовик отправлен на ремонт");
        }
    },

    ON_REPAIR(){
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


        public void changeDriver(Truck truck, Driver[] drivers) throws TruckException {
            System.out.println("Невозможно сменить водителя");
            throw new TruckException("Невозможно сменить водителя");
        }


        public void startRepair(Truck truck) throws TruckException {
            System.out.println("Грузовик уже в ремонте");
            throw new TruckException("Грузовик уже в ремонте");
        }
    },

    ON_ROUTE() {

        public void startDriving(Truck truck) throws TruckException {
            System.out.println("Грузовик уже в пути");
            throw new TruckException("Грузовик уже в пути");
        }


        public void changeDriver(Truck truck, Driver[] drivers) throws TruckException {
            System.out.println("Невозможно сменить водителя в пути");
            throw new TruckException("Невозможно сменить водителя в пути");

        }


        public void startRepair(Truck truck) {
            truck.setStateObj(new OnRepair());
            truck.setState("on_repair");
            System.out.println("Грузовик отправлен на ремонт");
        }
    }




}
