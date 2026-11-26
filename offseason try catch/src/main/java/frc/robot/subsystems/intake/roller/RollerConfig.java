package frc.robot.subsystems.intake.roller;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;

import static frc.robot.subsystems.intake.roller.RollerConstants.*;

public class RollerConfig {
    public static TalonFXConfiguration config() {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = STATOR_CURRENT_LIMIT;
        config.OpenLoopRamps.VoltageOpenLoopRampPeriod = 0.3;
        config.MotorOutput.Inverted = InvertedValue.CounterClockwise_Positive;
        config.Slot0.kS = kS;
        config.Slot0.kV = kV;
        config.Slot0.kA = kA;

        config.Slot0.kP = kP;
        config.Slot0.kI = kI;
        config.Slot0.kD = kD;

        config.Feedback.SensorToMechanismRatio = GEAR_RATIO;
        return config;
    }
}