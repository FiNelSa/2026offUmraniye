package frc.robot.subsystems.hood;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

public class HoodConstants {
    public static final int MOTOR_ID = 0;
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

    public static final Double FORWARD_LIMIT = 0.75;
    public static final Double REVERSE_LIMIT = -0.02;

    public static final Boolean FORWARD_LIMIT_ENABLED = true;
    public static final Boolean REVERSE_LIMIT_ENABLED = true;

    // 0.75 --- 0.0

    public static InterpolatingDoubleTreeMap[] HoodMaps = { HubHoodMap(), FeedHoodMap(), FeedHoodMap() };

    public static InterpolatingDoubleTreeMap HubHoodMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 0.08);
        treeMap.put(2.0, 0.16);
        treeMap.put(3.2, 0.28);
        treeMap.put(3.95, 0.34);
        treeMap.put(4.95, 0.42);
        return treeMap;
    }

    public static InterpolatingDoubleTreeMap FeedHoodMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(3.75, 0.45);
        treeMap.put(8.0, 0.60);
        treeMap.put(16.0, 0.65);

        return treeMap;
    }
}
