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
        InterpolatingDoubleTreeMap HUB_ROT = new InterpolatingDoubleTreeMap();
        HUB_ROT.put(0.75, 0.1769); // launch 74.0 deg, hit chance 100 %, speed tolerance 7.0 %
        HUB_ROT.put(3.0, 0.250); // launch 74.0 deg, hit chance 100 %, speed tolerance 7.0 %
        return HUB_ROT;
    }

    public static InterpolatingDoubleTreeMap FeedHoodMap() {
        InterpolatingDoubleTreeMap FREE_ROT = new InterpolatingDoubleTreeMap();
        FREE_ROT.put(3.0, 0.15); // launch 40.5 deg, hit chance 100 %, speed tolerance 11.5 %

        return FREE_ROT;
    }
}
