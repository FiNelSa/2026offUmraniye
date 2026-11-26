package frc.robot.subsystems.hood;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.signals.NeutralModeValue;

public class HoodConfig {
    public static TalonFXConfiguration Config(){
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.CurrentLimits.StatorCurrentLimit = HoodConstants.STATOR_CURRENT_LIMIT; 

        config.MotionMagic.MotionMagicCruiseVelocity = HoodConstants.CRUISE_VELOCITY; 
        config.MotionMagic.MotionMagicAcceleration = HoodConstants.ACCELERATION; 
        config.MotionMagic.MotionMagicJerk = HoodConstants.JERK;

        config.Slot0.kS = HoodConstants.kS;
        config.Slot0.kV = HoodConstants.kV;
        config.Slot0.kA = HoodConstants.kA;

        config.Slot0.kP = HoodConstants.kP;
        config.Slot0.kI = HoodConstants.kI;
        config.Slot0.kD = HoodConstants.kD;
        
        config.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        config.Feedback.SensorToMechanismRatio = HoodConstants.GEAR_RATIO;

        config.MotorOutput.NeutralMode = NeutralModeValue.Coast;

        config.HardwareLimitSwitch.ForwardLimitAutosetPositionEnable = HoodConstants.FORWARD_LIMIT_ENABLED;
        config.HardwareLimitSwitch.ForwardLimitAutosetPositionValue = HoodConstants.FORWARD_LIMIT;
        
        config.HardwareLimitSwitch.ReverseLimitAutosetPositionEnable = HoodConstants.REVERSE_LIMIT_ENABLED;
        config.HardwareLimitSwitch.ReverseLimitAutosetPositionValue = HoodConstants.REVERSE_LIMIT;

        return config;}}
