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


        Driver[] drivers = FileUtil.readDriverFile();

        for(Driver t : drivers) {
            System.out.println(t);


        }

        }





}