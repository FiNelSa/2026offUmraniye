// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.midPoint;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

/** Add your docs here. */
public class MidConfig {
    public static TalonFXConfiguration feederConfig() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = MidConstants.FeederConstants.STATOR_CURRENT_LIMIT;
        config.OpenLoopRamps.VoltageOpenLoopRampPeriod = 0.3;
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;

        config.MotionMagic.MotionMagicCruiseVelocity = MidConstants.FeederConstants.CRUISE_VELOCITY;
        config.MotionMagic.MotionMagicAcceleration = MidConstants.FeederConstants.ACCELERATION;
        config.MotionMagic.MotionMagicJerk = MidConstants.FeederConstants.JERK;

        config.Slot0.kS = MidConstants.FeederConstants.kS;
        config.Slot0.kV = MidConstants.FeederConstants.kV;
        config.Slot0.kA = MidConstants.FeederConstants.kA;

        config.Slot0.kP = MidConstants.FeederConstants.kP;
        config.Slot0.kI = MidConstants.FeederConstants.kI;
        config.Slot0.kD = MidConstants.FeederConstants.kD;

        config.Feedback.SensorToMechanismRatio = MidConstants.FeederConstants.GEAR_RATIO;
        config.CurrentLimits.StatorCurrentLimitEnable = true;
        config.CurrentLimits.StatorCurrentLimit = 100.0; // torque; was 70
        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = 60.0;
        config.CurrentLimits.SupplyCurrentLowerLimit = 50.0; // default is 40 after 1 s
        config.CurrentLimits.SupplyCurrentLowerTime = 1.0;
        return config;
    }

    public static TalonFXConfiguration indexerConfig() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = MidConstants.IndexerConstants.ACTIVE_STATOR_CURRENT_LIMIT;
        config.OpenLoopRamps.VoltageOpenLoopRampPeriod = 0.3;
        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        config.MotionMagic.MotionMagicCruiseVelocity = MidConstants.IndexerConstants.CRUISE_VELOCITY;
        config.MotionMagic.MotionMagicAcceleration = MidConstants.IndexerConstants.ACCELERATION;
        config.MotionMagic.MotionMagicJerk = MidConstants.IndexerConstants.JERK;

        config.Slot0.kS = MidConstants.IndexerConstants.kS;
        config.Slot0.kV = MidConstants.IndexerConstants.kV;
        config.Slot0.kA = MidConstants.IndexerConstants.kA;

        config.Slot0.kP = MidConstants.IndexerConstants.kP;
        config.Slot0.kI = MidConstants.IndexerConstants.kI;
        config.Slot0.kD = MidConstants.IndexerConstants.kD;

        config.Feedback.SensorToMechanismRatio = MidConstants.IndexerConstants.GEAR_RATIO;
        config.CurrentLimits.StatorCurrentLimitEnable = true;
        config.CurrentLimits.StatorCurrentLimit = 100.0; // torque; was 70
        config.CurrentLimits.SupplyCurrentLimitEnable = true;
        config.CurrentLimits.SupplyCurrentLimit = 60.0;
        config.CurrentLimits.SupplyCurrentLowerLimit = 50.0; // default is 40 after 1 s
        config.CurrentLimits.SupplyCurrentLowerTime = 1.0;
        return config;
    }
}
