// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake.driver;

import static frc.robot.subsystems.intake.driver.DriverConstants.*;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

/** Add your docs here. */
public class DriverConfig {
    public static TalonFXConfiguration config() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = STATOR_CURRENT_LIMIT;
        config.OpenLoopRamps.VoltageOpenLoopRampPeriod = 0.3;
        config.Slot0.kS = kS;
        config.Slot0.kV = kV;
        config.Slot0.kA = kA;

        config.Slot0.kP = kP;
        config.Slot0.kI = kI;
        config.Slot0.kD = kD;

        config.Feedback.SensorToMechanismRatio =GEAR_RATIO;
        
        config.MotorOutput.Inverted=InvertedValue.Clockwise_Positive;
        return config;
    }
}