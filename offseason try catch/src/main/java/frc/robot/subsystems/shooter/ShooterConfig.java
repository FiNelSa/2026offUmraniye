// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

/** Add your docs here. */
public class ShooterConfig {
    public static TalonFXConfiguration config(){
    TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = ShooterConstants.STATOR_CURRENT_LIMIT; 

        config.MotionMagic.MotionMagicCruiseVelocity = ShooterConstants.CRUISE_VELOCITY; 
        config.MotionMagic.MotionMagicAcceleration = ShooterConstants.ACCELERATION; 
        config.MotionMagic.MotionMagicJerk = ShooterConstants.JERK;

        config.Slot0.kS = ShooterConstants.kS;
        config.Slot0.kV = ShooterConstants.kV;
        config.Slot0.kA = ShooterConstants.kA;

        config.Slot0.kP = ShooterConstants.kP;
        config.Slot0.kI = ShooterConstants.kI;
        config.Slot0.kD = ShooterConstants.kD;

        config.Feedback.SensorToMechanismRatio = ShooterConstants.GEAR_RATIO;

        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;

        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;
        return config;
    }

}
