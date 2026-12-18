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
        InterpolatingDoubleTreeMap HUB_RPS = new InterpolatingDoubleTreeMap();
        HUB_RPS.put(0.75, 38.95); // launch 74.0 deg, hit chance 100 %, speed tolerance 7.0 %
        HUB_RPS.put(1.00, 40.18); // launch 72.0 deg, hit chance 100 %, speed tolerance 8.5 %
        HUB_RPS.put(1.25, 41.29); // launch 70.0 deg, hit chance 100 %, speed tolerance 8.5 %
        HUB_RPS.put(1.50, 42.32); // launch 68.0 deg, hit chance 100 %, speed tolerance 8.0 %
        HUB_RPS.put(1.75, 43.31); // launch 66.0 deg, hit chance 100 %, speed tolerance 7.0 %
        HUB_RPS.put(2.00, 44.28); // launch 64.0 deg, hit chance 100 %, speed tolerance 6.5 %
        HUB_RPS.put(2.25, 45.41); // launch 62.5 deg, hit chance 100 %, speed tolerance 6.0 %
        HUB_RPS.put(2.50, 47.02); // launch 62.5 deg, hit chance 99 %, speed tolerance 6.0 %
        HUB_RPS.put(2.75, 48.61); // launch 62.5 deg, hit chance 98 %, speed tolerance 5.5 %
        HUB_RPS.put(3.00, 50.20); // launch 62.5 deg, hit chance 97 %, speed tolerance 5.5 %
        HUB_RPS.put(3.25, 51.77); // launch 62.5 deg, hit chance 97 %, speed tolerance 5.0 %
        HUB_RPS.put(3.50, 53.33); // launch 62.5 deg, hit chance 97 %, speed tolerance 5.0 %
        HUB_RPS.put(3.75, 54.87); // launch 62.5 deg, hit chance 97 %, speed tolerance 5.0 %
        HUB_RPS.put(4.00, 55.27); // launch 60.5 deg, hit chance 92 %, speed tolerance 4.5 %
        HUB_RPS.put(4.25, 55.99); // launch 59.0 deg, hit chance 92 %, speed tolerance 4.0 %
        HUB_RPS.put(4.50, 57.36); // launch 59.0 deg, hit chance 92 %, speed tolerance 4.0 %
        HUB_RPS.put(4.75, 58.27); // launch 58.0 deg, hit chance 91 %, speed tolerance 4.0 %
        HUB_RPS.put(5.00, 59.38); // launch 57.5 deg, hit chance 90 %, speed tolerance 3.5 %
        HUB_RPS.put(5.25, 59.91); // launch 55.5 deg, hit chance 89 %, speed tolerance 3.5 %
        HUB_RPS.put(5.50, 60.57); // launch 53.5 deg, hit chance 89 %, speed tolerance 3.5 %
        HUB_RPS.put(5.75, 61.36); // launch 51.5 deg, hit chance 89 %, speed tolerance 3.0 %
        HUB_RPS.put(6.00, 62.29); // launch 49.5 deg, hit chance 89 %, speed tolerance 3.0 %
        HUB_RPS.put(6.25, 63.35); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(6.50, 64.43); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(6.75, 65.51); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(7.00, 66.58); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(7.25, 67.65); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(7.50, 68.71); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(7.75, 69.76); // launch 47.5 deg, hit chance 89 %, speed tolerance 2.5 %
        HUB_RPS.put(8.00, 70.82); // launch 47.5 deg, hit chance 88 %, speed tolerance 2.5 %

        return HUB_RPS;
    }

    public static InterpolatingDoubleTreeMap FeederRPMMap() {
        InterpolatingDoubleTreeMap FREE_RPS = new InterpolatingDoubleTreeMap();
        FREE_RPS.put(0.50, 13.43); // launch 40.5 deg, hit chance 100 %, speed tolerance 11.5 %
        FREE_RPS.put(1.00, 15.01); // launch 40.5 deg, hit chance 100 %, speed tolerance 30.0 %
        FREE_RPS.put(1.50, 20.65); // launch 40.5 deg, hit chance 100 %, speed tolerance 22.5 %
        FREE_RPS.put(2.00, 25.35); // launch 40.5 deg, hit chance 100 %, speed tolerance 16.0 %
        FREE_RPS.put(2.50, 29.46); // launch 40.5 deg, hit chance 100 %, speed tolerance 12.5 %
        FREE_RPS.put(3.00, 33.17); // launch 40.5 deg, hit chance 100 %, speed tolerance 10.0 %
        FREE_RPS.put(3.50, 36.57); // launch 40.5 deg, hit chance 100 %, speed tolerance 8.5 %
        FREE_RPS.put(4.00, 39.74); // launch 40.5 deg, hit chance 100 %, speed tolerance 7.5 %
        FREE_RPS.put(4.50, 42.74); // launch 40.5 deg, hit chance 100 %, speed tolerance 6.5 %
        FREE_RPS.put(5.00, 45.58); // launch 40.5 deg, hit chance 100 %, speed tolerance 5.5 %
        FREE_RPS.put(5.50, 48.30); // launch 40.5 deg, hit chance 100 %, speed tolerance 5.0 %
        FREE_RPS.put(6.00, 50.91); // launch 40.5 deg, hit chance 96 %, speed tolerance 4.5 %
        FREE_RPS.put(6.50, 53.44); // launch 40.5 deg, hit chance 89 %, speed tolerance 4.5 %
        FREE_RPS.put(7.00, 55.89); // launch 40.5 deg, hit chance 89 %, speed tolerance 4.0 %
        FREE_RPS.put(7.50, 58.27); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.5 %
        FREE_RPS.put(8.00, 60.59); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.5 %
        FREE_RPS.put(8.50, 62.87); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.5 %
        FREE_RPS.put(9.00, 65.09); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.0 %
        FREE_RPS.put(9.50, 67.28); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.0 %
        FREE_RPS.put(10.00, 69.43); // launch 40.5 deg, hit chance 89 %, speed tolerance 3.0 %
        FREE_RPS.put(10.50, 71.55); // launch 40.5 deg, hit chance 89 %, speed tolerance 2.5 %
        FREE_RPS.put(11.00, 73.63); // launch 40.5 deg, hit chance 89 %, speed tolerance 2.5 %
        FREE_RPS.put(11.50, 75.70); // launch 40.5 deg, hit chance 89 %, speed tolerance 2.5 %
        FREE_RPS.put(12.00, 77.73); // launch 40.5 deg, hit chance 88 %, speed tolerance 2.5 %
        FREE_RPS.put(12.50, 79.75); // launch 40.5 deg, hit chance 80 %, speed tolerance 2.5 %
        FREE_RPS.put(13.00, 81.84); // launch 42.0 deg, hit chance 55 %, speed tolerance 2.0 %
        FREE_RPS.put(13.50, 83.90); // launch 42.5 deg, hit chance 55 %, speed tolerance 2.0 %
        FREE_RPS.put(14.00, 85.82); // launch 42.0 deg, hit chance 42 %, speed tolerance 2.0 %
        
        return FREE_RPS;
    }

}
