// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake.roller;

public class RollerConstants {
    public static final int L_MOTOR_ID = 56;
    public static final int R_MOTOR_ID = 57;

    public static final Double ACTIVE_STATOR_LIMIT = 40.0;

    public static final Double STATOR_CURRENT_LIMIT = 50.0;

    public static final Double CRUISE_VELOCITY = 100.0;
    public static final Double ACCERELATION = 200.0;
    public static final Double JERK = 0.0;

    public static final Double kS = 0.25;
    public static final Double kV = 0.12;
    public static final Double kA = 0.01;

    public static final Double kP = 20.0;
    public static final Double kI = 0.0;
    public static final Double kD = 0.0;

    public static final Double GEAR_RATIO = 1.4;
    public static final Double FORWARD_LIMIT = 20.5;
    public static final Double REVERSE_LIMIT = -0.02;

    public static final Boolean FORWARD_LIMIT_ENABLED = false;
    public static final Boolean REVERSE_LIMIT_ENABLED = false;
}