package util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Driver;
import model.Truck;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileUtil {
    private static final Path TRUCK_PATH = Paths.get("src/data/trucks.json");
    private static final Path DRIVER_PATH = Paths.get("src/data/drivers.json");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private FileUtil() {}

    public static Driver[] readDriverFile() {

        try {
            String read = Files.readString(DRIVER_PATH);
            return GSON.fromJson(read, Driver[].class);

        } catch (IOException e) {
            return new Driver[3];
        }

    }


    public static Truck[] readTruckFile() {

        try {
            String read = Files.readString(TRUCK_PATH);
            return GSON.fromJson(read, Truck[].class);

        } catch (IOException e) {
            return new Truck[3];
        }

    }

    public static void writeTruckFile(Truck[] trucks) {
        String newJson = GSON.toJson(trucks);
        byte[] strToBytes = newJson.getBytes();

        try {
            Files.write(TRUCK_PATH, strToBytes);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
