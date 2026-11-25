// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.interpolation.InterpolatingDoubleTreeMap;

/** Add your docs here. */
public class TurretConstants {
    public static final int MOTOR_ID = 8;
    public static final Double TOLERANCE = 5.0;
    public static final Double STATOR_CURRENT_LIMIT = 80.0;

    public static final Double CRUISE_VELOCITY = Double.POSITIVE_INFINITY;
    public static final Double ACCELERATION = Double.POSITIVE_INFINITY;
    public static final Double JERK = 0.0;

    public static final Double kS = 0.25;
    public static final Double kV = 0.119;
    public static final Double kA = 0.01;

    public static final Double kP = 0.01;
    public static final Double kI = 0.01;
    public static final Double kD = 0.01;

    public static final Double GEAR_RATIO = 46.5;

    public static final Translation2d TURRET_OFFSET = new Translation2d(-137.0, 136);

    public static InterpolatingDoubleTreeMap[] TimeMaps = { HubTimeMap(), FeederTimeMap(), FeederTimeMap() };

    public static InterpolatingDoubleTreeMap HubTimeMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 1.0);
        treeMap.put(3.75, 1.0);

        return treeMap;
    }

    public static InterpolatingDoubleTreeMap FeederTimeMap() {
        InterpolatingDoubleTreeMap treeMap = new InterpolatingDoubleTreeMap();
        treeMap.put(1.3, 1.0);
        treeMap.put(3.75, 1.0);

        return treeMap;
    }
}
