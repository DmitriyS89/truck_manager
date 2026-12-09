package model;

import exception.TruckException;
import state.OnBase;
import state.OnRepair;
import state.OnRoute;
import state.State;
import java.util.Objects;

public class Truck {

    private int id;
    private String name;
    private String driver;
    private String state;
    private transient State stateObj;



    public void print() {
        System.out.printf("#             : %s%n", id);
        System.out.printf("Truck         : %s%n", name);
        System.out.printf("Driver        : %s%n", driver);
        System.out.printf("Truck state   : %s%n", state.trim().isEmpty() || state == null ? "" : "On " + state);
    }

    private void initStateObj() {
        switch (state) {
            case "on_base":
                stateObj = new OnBase();
                break;
            case "on_route":
                stateObj = new OnRoute();
                break;
            case "on_repair":
                stateObj = new OnRepair();
                break;
            default:
                stateObj = new OnBase();
                state = "on_base";
                break;

        }
    }

    public void startDriving() {
        initStateObj();
        try{
            stateObj.startDriving(this);

        } catch (TruckException e) {
            e.printStackTrace();
        }

    }

    public void changeDriver(Driver[] drivers) {
        initStateObj();
        if(Objects.isNull(stateObj)) {
            initStateObj();

        }
        try {
            stateObj.changeDriver(this, drivers);

        } catch (TruckException e) {
            e.printStackTrace();
        }
    }

    public void startRepair() {
        initStateObj();
        try {
            stateObj.startRepair(this);

        } catch (TruckException e) {
            e.printStackTrace();
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setStateObj(State stateObj) {
        this.stateObj = stateObj;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    @Override
    public String toString() {
        return "Truck{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", driver='" + driver + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
