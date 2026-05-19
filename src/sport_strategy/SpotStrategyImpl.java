package sport_strategy;

import entity.Sport;
import enums.VehicleType;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpotStrategyImpl implements SpotStrategy{
    @Override
    public Sport getSpot(String vehicleType, HashMap<String, HashMap<String, List<Sport>>> spots) {
        if(spots == null) {
            return null;
        }
        if(vehicleType == VehicleType.BIKE.name()) {
            for (Map.Entry<String, HashMap <String, List<Sport>>> entry : spots.entrySet()) {
                HashMap<String, List<Sport>> floorSports = entry.getValue();
                if(floorSports.containsKey(VehicleType.BIKE.name())) {
                    List<Sport> bikes = floorSports.get("BIKE");
                    for(Sport sport : bikes) {
                        if(sport.isAvailable()) {
                            return sport;
                        }
                    }
                }
            }
            return null;
        } else if(vehicleType == VehicleType.CAR.name()) {
            for(Map.Entry<String, HashMap<String, List<Sport>>> entry : spots.entrySet()) {
                HashMap<String, List<Sport>> floorSports = entry.getValue();
                if(floorSports.containsKey(VehicleType.CAR.name())) {
                    List<Sport> cars = floorSports.get("CAR");
                    for(Sport sport : cars) {
                        if(sport.isAvailable()) {
                            return sport;
                        }
                    }
                }
            }
            return null;
        }
        return null;
    }
}
