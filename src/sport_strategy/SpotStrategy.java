package sport_strategy;

import entity.Sport;
import enums.VehicleType;

import java.util.HashMap;
import java.util.List;

public interface SpotStrategy {
    public Sport getSpot(String vehicleType, HashMap<String, HashMap<String, List<Sport>>> spots);
}
