import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Driver;
import model.Truck;
import state.OnBase;
import util.FileUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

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