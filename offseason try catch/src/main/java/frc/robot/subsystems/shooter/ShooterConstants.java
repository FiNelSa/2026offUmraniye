// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

/** Add your docs here. */
public class ShooterConstants {
    public static final int MOTOR_ID1 = 53;
    public static final int MOTOR_ID2 = 62;
    public static final int MOTOR_ID3 = 25;

    public static final Double TOLERANCE = 50.0;
    public static final Double STATOR_CURRENT_LIMIT = 50.0;

    public static final Double CRUISE_VELOCITY = 10000.0;
    public static final Double ACCELERATION = 400.0;
    public static final Double JERK = 0.0;

    public static final Double kS = 0.25;
    public static final Double kV = 0.119;
    public static final Double kA = 0.01;

    public static final Double kP = 4.0;
    public static final Double kI = 0.0;
    public static final Double kD = 0.0;

    public static final Double GEAR_RATIO = 2.0;

    public static InterpolatingDoubleTreeMap[] RPMMaps = { HubRPMMap(), FeederRPMMap(), FeederRPMMap() };

    public static InterpolatingDoubleTreeMap HubRPMMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 2500.0);
        treeMap.put(2.0, 2600.0);
        treeMap.put(3.2, 2750.0);
        treeMap.put(3.95, 2850.0);
        treeMap.put(4.95, 2900.0);

        return treeMap;
    }

    public static InterpolatingDoubleTreeMap FeederRPMMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(3.75, 2600.0);
        treeMap.put(8.0, 2900.0);
        treeMap.put(16.0, 2900.0);

        return treeMap;
    }

}
