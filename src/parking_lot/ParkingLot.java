package parking_lot;

import entity.Sport;
import enums.VehicleType;
import sport_strategy.SpotStrategy;
import sport_strategy.SpotStrategyImpl;
import vehicle.Vehicle;

import java.util.HashMap;
import java.util.List;

public class ParkingLot {
    public static void main(String[] args) {
        HashMap<String, HashMap<String, List<Sport>>> parkingSlots = new HashMap<>();
        HashMap<String, List<Sport>> level1Slots = new HashMap<>();
        level1Slots.put("CAR", List.of(new Sport("C1", true), new Sport("C2", true)));
        level1Slots.put("Bike", List.of(new Sport("B1", true), new Sport("B2", true)));
        parkingSlots.put("Floor1", level1Slots);

        Vehicle car1 = new Vehicle("KA1234", VehicleType.CAR);
        SpotStrategy spotStrategy = new SpotStrategyImpl();
        Sport car1Slot = spotStrategy.getSpot(VehicleType.CAR.name(), parkingSlots);
        car1.park(car1Slot);
    }
}