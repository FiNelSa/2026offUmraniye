// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class TurretConfig {

  public static TalonFXConfiguration config() {
    TalonFXConfiguration config = new TalonFXConfiguration();
    config.CurrentLimits.StatorCurrentLimit = TurretConstants.STATOR_CURRENT_LIMIT;

    config.MotionMagic.MotionMagicCruiseVelocity = TurretConstants.CRUISE_VELOCITY;
    config.MotionMagic.MotionMagicAcceleration = TurretConstants.ACCELERATION;
    config.MotionMagic.MotionMagicJerk = TurretConstants.JERK;

    config.Slot0.kS = TurretConstants.kS;
    config.Slot0.kV = TurretConstants.kV;
    config.Slot0.kA = TurretConstants.kA;

    config.Slot0.kP = TurretConstants.kP;
    config.Slot0.kI = TurretConstants.kI;
    config.Slot0.kD = TurretConstants.kD;

    config.Feedback.SensorToMechanismRatio = TurretConstants.GEAR_RATIO;

    config.MotorOutput.NeutralMode = NeutralModeValue.Coast;

    config.HardwareLimitSwitch.ForwardLimitAutosetPositionEnable = TurretConstants.FORWARD_LIMIT_ENABLED;
    config.HardwareLimitSwitch.ForwardLimitAutosetPositionValue = TurretConstants.FORWARD_LIMIT;
    
    config.HardwareLimitSwitch.ReverseLimitAutosetPositionEnable = TurretConstants.REVERSE_LIMIT_ENABLED;
    config.HardwareLimitSwitch.ReverseLimitAutosetPositionValue = TurretConstants.REVERSE_LIMIT;

    return config;

  }
}
