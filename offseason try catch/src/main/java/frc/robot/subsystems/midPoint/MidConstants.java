// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.midPoint;


/** Add your docs here. */
public class MidConstants {
    public static final int FEEDER_L_ID = 51;
    public static final int FEEDER_R_ID = 58;
    public static final int INDEXER_ID = 52;

    public static class FeederConstants {
        public static final Double VOLTAGE_OUT = 7.0;
        public static final Double ACTIVE_STATOR_CURRENT_LIMIT = 40.0;
        public static final Double CRUISE_VELOCITY = Double.POSITIVE_INFINITY;
        public static final Double ACCELERATION = Double.POSITIVE_INFINITY;
        public static final Double JERK = 0.0;

        public static final Double kS = 0.25;
        public static final Double kV = 0.119;
        public static final Double kA = 0.01;

        public static final Double kP = 0.01;
        public static final Double kI = 0.01;
        public static final Double kD = 0.01;
        public static final Double GEAR_RATIO = 2.0;
    }

    public static class IndexerConstants {
        public static final Double VOLTAGE_OUT = 7.0;
        public static final Double ACTIVE_STATOR_CURRENT_LIMIT = 40.0;
        public static final Double CRUISE_VELOCITY = Double.POSITIVE_INFINITY;
        public static final Double ACCELERATION = Double.POSITIVE_INFINITY;
        public static final Double JERK = 0.0;

        public static final Double kS = 0.25;
        public static final Double kV = 0.119;
        public static final Double kA = 0.01;

        public static final Double kP = 0.01;
        public static final Double kI = 0.01;
        public static final Double kD = 0.01;
        public static final Double GEAR_RATIO = 2.0;
  }
}
