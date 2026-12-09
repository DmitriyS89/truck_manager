import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Truck;
import state.OnBase;
import util.FileUtil;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {


        Truck[] trucks = FileUtil.readFile();

        for(Truck t : trucks) {
            System.out.println(t);
            t.setStateObj(new OnBase());

        }

        trucks[0].startDriving();
        trucks[0].startDriving();
        trucks[0].changeDriver();
        trucks[0].startRepair();
        trucks[0].startRepair();
        trucks[0].changeDriver();
        trucks[0].startDriving();

        FileUtil.writeFile(trucks);






        }





}