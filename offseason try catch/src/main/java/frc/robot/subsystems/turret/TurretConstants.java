// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

/** Add your docs here. */
public class TurretConstants {
    public static final int MOTOR_ID = 50;
    public static final Double TOLERANCE = 5.0;
    public static final Double STATOR_CURRENT_LIMIT = 60.0;

    public static final Double CRUISE_VELOCITY = 400.0;
    public static final Double ACCELERATION = 400.0;
    public static final Double JERK = 0.0;

    public static final Double kS = 0.25;
    public static final Double kV = 0.14;
    public static final Double kA = 0.01;

    public static final Double kP = 200.0;
    public static final Double kI = 0.0;
    public static final Double kD = 0.0;

    public static final Double GEAR_RATIO = 46.5;

    public static final Double FORWARD_LIMIT = 0.15;
    public static final Double REVERSE_LIMIT = -0.85;

    public static final Boolean FORWARD_LIMIT_ENABLED = true;
    public static final Boolean REVERSE_LIMIT_ENABLED = true;

    public static final Translation2d TURRET_OFFSET = new Translation2d(-0.137, -0.136);

    public static InterpolatingDoubleTreeMap[] TimeMaps = { HubTimeMap(), FeederTimeMap(), FeederTimeMap() };

    public static InterpolatingDoubleTreeMap HubTimeMap() {
        InterpolatingDoubleTreeMap HUB_TIME_TO_TARGET = new InterpolatingDoubleTreeMap();
        HUB_TIME_TO_TARGET.put(0.75, 0.7997);
        HUB_TIME_TO_TARGET.put(1.00, 0.8362);
        HUB_TIME_TO_TARGET.put(1.25, 0.8627);
        HUB_TIME_TO_TARGET.put(1.50, 0.8822);
        HUB_TIME_TO_TARGET.put(1.75, 0.8966);
        HUB_TIME_TO_TARGET.put(2.00, 0.9069);
        HUB_TIME_TO_TARGET.put(2.25, 0.9273);
        HUB_TIME_TO_TARGET.put(2.50, 0.9843);
        HUB_TIME_TO_TARGET.put(2.75, 1.0387);
        HUB_TIME_TO_TARGET.put(3.00, 1.0909);
        HUB_TIME_TO_TARGET.put(3.25, 1.1412);
        HUB_TIME_TO_TARGET.put(3.50, 1.1899);
        HUB_TIME_TO_TARGET.put(3.75, 1.2372);
        HUB_TIME_TO_TARGET.put(4.00, 1.2188);
        HUB_TIME_TO_TARGET.put(4.25, 1.2158);
        HUB_TIME_TO_TARGET.put(4.50, 1.2565);
        HUB_TIME_TO_TARGET.put(4.75, 1.2657);
        HUB_TIME_TO_TARGET.put(5.00, 1.2886);
        HUB_TIME_TO_TARGET.put(5.25, 1.2661);
        HUB_TIME_TO_TARGET.put(5.50, 1.2442);
        HUB_TIME_TO_TARGET.put(5.75, 1.2227);
        HUB_TIME_TO_TARGET.put(6.00, 1.2014);
        HUB_TIME_TO_TARGET.put(6.25, 1.1801);
        HUB_TIME_TO_TARGET.put(6.50, 1.2087);
        HUB_TIME_TO_TARGET.put(6.75, 1.2368);
        HUB_TIME_TO_TARGET.put(7.00, 1.2646);
        HUB_TIME_TO_TARGET.put(7.25, 1.2920);
        HUB_TIME_TO_TARGET.put(7.50, 1.3190);
        HUB_TIME_TO_TARGET.put(7.75, 1.3457);
        HUB_TIME_TO_TARGET.put(8.00, 1.3720);

        return HUB_TIME_TO_TARGET;
    }

    public static InterpolatingDoubleTreeMap FeederTimeMap() {
        InterpolatingDoubleTreeMap FREE_TIME_TO_TARGET = new InterpolatingDoubleTreeMap();
        FREE_TIME_TO_TARGET.put(0.50, 0.4841);
        FREE_TIME_TO_TARGET.put(1.00, 0.5059);
        FREE_TIME_TO_TARGET.put(1.50, 0.5882);
        FREE_TIME_TO_TARGET.put(2.00, 0.6614);
        FREE_TIME_TO_TARGET.put(2.50, 0.7282);
        FREE_TIME_TO_TARGET.put(3.00, 0.7903);
        FREE_TIME_TO_TARGET.put(3.50, 0.8488);
        FREE_TIME_TO_TARGET.put(4.00, 0.9042);
        FREE_TIME_TO_TARGET.put(4.50, 0.9573);
        FREE_TIME_TO_TARGET.put(5.00, 1.0082);
        FREE_TIME_TO_TARGET.put(5.50, 1.0575);
        FREE_TIME_TO_TARGET.put(6.00, 1.1053);
        FREE_TIME_TO_TARGET.put(6.50, 1.1517);
        FREE_TIME_TO_TARGET.put(7.00, 1.1971);
        FREE_TIME_TO_TARGET.put(7.50, 1.2414);
        FREE_TIME_TO_TARGET.put(8.00, 1.2848);
        FREE_TIME_TO_TARGET.put(8.50, 1.3275);
        FREE_TIME_TO_TARGET.put(9.00, 1.3695);
        FREE_TIME_TO_TARGET.put(9.50, 1.4108);
        FREE_TIME_TO_TARGET.put(10.00, 1.4515);
        FREE_TIME_TO_TARGET.put(10.50, 1.4918);
        FREE_TIME_TO_TARGET.put(11.00, 1.5315);
        FREE_TIME_TO_TARGET.put(11.50, 1.5709);
        FREE_TIME_TO_TARGET.put(12.00, 1.6098);
        FREE_TIME_TO_TARGET.put(12.50, 1.6485);
        FREE_TIME_TO_TARGET.put(13.00, 1.7305);
        FREE_TIME_TO_TARGET.put(13.50, 1.7849);
        FREE_TIME_TO_TARGET.put(14.00, 1.8085);

        return FREE_TIME_TO_TARGET;
    }
}
