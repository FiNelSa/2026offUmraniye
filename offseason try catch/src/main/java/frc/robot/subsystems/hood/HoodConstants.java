package frc.robot.subsystems.hood;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

public class HoodConstants {
    public static final int MOTOR_ID = 40;
    public static final Double TOLERANCE = 5.0;
    public static final Double STATOR_CURRENT_LIMIT = 20.0;

    public static final Double CRUISE_VELOCITY = 1000.0; // TODO: Adjust
    public static final Double ACCELERATION = 1000.0;
    public static final Double JERK = 0.0;

    public static final Double kS = 0.25;
    public static final Double kV = 0.12;
    public static final Double kA = 0.01;

    public static final Double kP = 40.0;
    public static final Double kI = 5.0;
    public static final Double kD = 0.1;
    public static final Double GEAR_RATIO = 16.40625;

    public static InterpolatingDoubleTreeMap[] HoodMaps = { HubHoodMap(), FeederHoodMap(), FeederHoodMap() };

    public static InterpolatingDoubleTreeMap HubHoodMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 0.5);
        treeMap.put(3.75, 3.0);
        return treeMap;
    }

    public static InterpolatingDoubleTreeMap FeederHoodMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 4.0);
        treeMap.put(3.75, 4.0);

        return treeMap;
    }
}
