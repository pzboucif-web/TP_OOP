
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) throws InvalidPlacementException {

        // 1. Create intersections

        PriorityIntersection e1 =
            new PriorityIntersection("E1", "Entry 1");

        PriorityIntersection e2 =
            new PriorityIntersection("E2", "Entry 2");

        TrafficLightIntersection l =
            new TrafficLightIntersection("L", "Traffic lights");

        PriorityIntersection p =
            new PriorityIntersection("P", "Priority P");

        TrafficOfficer saidi =
            new TrafficOfficer("Saidi", "1001");

        OfficerIntersection o =
            new OfficerIntersection("O", "Officer O", saidi);

        PriorityIntersection x =
            new PriorityIntersection("X", "Exit X");


        // 2. Create district

        District district = new District("Traffic District");

        district.addIntersection(e1);
        district.addIntersection(e2);
        district.addIntersection(l);
        district.addIntersection(p);
        district.addIntersection(o);
        district.addIntersection(x);


        // 3. Create roads

        UrbanStreet r1 =
            new UrbanStreet("R1", e1, l, 300, 50);

        UrbanStreet r2 =
            new UrbanStreet("R2", e2, l, 300, 50);

        MotorwaySection r3 =
            new MotorwaySection("R3", l, p, 600, 90, 60);

        UrbanStreet r4 =
            new UrbanStreet("R4", l, p, 210, 50);

        r4.closeToHeavyVehicles();

        UrbanStreet r5 =
            new UrbanStreet("R5", p, o, 300, 50);

        UrbanStreet r7 =
            new UrbanStreet("R7", e2, o, 150, 50);

        UrbanStreet r6 =
            new UrbanStreet("R6", o, x, 200, 50);


        // 4. Add roads in the required order

        district.addRoad(r1);
        district.addRoad(r2);
        district.addRoad(r3);
        district.addRoad(r4);
        district.addRoad(r5);
        district.addRoad(r7);
        district.addRoad(r6);


        // 5. Configure main roads

        p.setMainRoad(r3);
        x.setMainRoad(r6);


        // 6. Configure traffic lights

        l.getFirstLight().addControlledRoad(r1);
        l.getSecondLight().addControlledRoad(r2);

        // =====================================
        // 6. CREATE VEHICLES
        // =====================================

        Vehicle v1 = new PrivateVehicle(
            "V1", 150, 72,
            Arrays.asList(r1, r3, r5, r6), false
        );

        Vehicle v2 = new HeavyVehicle(
            "V2", 90, 54,
            Arrays.asList(r2, r4, r5, r6), true
        );

        Vehicle v3 = new EmergencyVehicle(
            "V3", 160, 90,
            Arrays.asList(r1, r3, r5, r6), false
        );

        Vehicle v4 = new PrivateVehicle(
            "V4", 120, 36,
            Arrays.asList(r7, r6), false
        );

        Vehicle v5 = new PrivateVehicle(
            "V5", 45, 45,
            Arrays.asList(r1, r3, r5, r6), false
        );


        // =====================================
        // 7. CREATE SCENARIO
        // =====================================

        Scenario scenario = new Scenario();

        scenario.addVehicle(v1);
        scenario.addVehicle(v2);
        scenario.addVehicle(v3);
        scenario.addVehicle(v4);
        scenario.addVehicle(v5);


        // =====================================
        // 8. CREATE PLACEMENT A
        // =====================================

        Placement placement = new Placement();

        Radar radar = new Radar(r1, 155, 5);

        EnforcementOfficer benali =
            new EnforcementOfficer("Benali", "2001", r4, 100);

        RedLightCamera camera =
            new RedLightCamera(r2, r2.getLengthMeters());

        placement.addUnit(radar);
        placement.addUnit(benali);
        placement.addUnit(camera);


        // =====================================
        // 9. RUN SIMULATION
        // =====================================

        Simulation simulation =
            new Simulation(district, scenario, placement);

        simulation.run();
    }
}