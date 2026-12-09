
import model.Driver;
import model.Truck;

import util.FileUtil;

public class Main {
    public static void main(String[] args) {


        Truck[] trucks = FileUtil.readTruckFile();
        Driver[] drivers = FileUtil.readDriverFile();

        if (trucks.length == 0 || drivers.length == 0) {
            System.out.println("Нет данных. Дальнейшая работа невозможна");}

        Truck truck = trucks[1];
        truck.changeDriver(drivers);
        truck.startDriving();
        truck.changeDriver(drivers);
        truck.startDriving();
        truck.startRepair();
        truck.changeDriver(drivers);
        truck.startDriving();



    }







}