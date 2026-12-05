// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake.roller;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

import static frc.robot.subsystems.intake.roller.RollerConstants.*;

/** Add your docs here. */
public class Roller {
    private static Roller instance;

    public static Roller getInstance() {
        if (instance == null)
            instance = new Roller();
        return instance;
    }

    private final TalonFX leftMotor;
    private final TalonFX rightMotor;
    private final VoltageOut voltageOut;

    public Roller() {
        leftMotor = new TalonFX(RollerConstants.L_MOTOR_ID, "Canivore");
        rightMotor = new TalonFX(RollerConstants.R_MOTOR_ID, "Canivore");

        leftMotor.getConfigurator().apply(RollerConfig.config());
        rightMotor.getConfigurator().apply(RollerConfig.config());

        rightMotor.setControl(new Follower(leftMotor.getDeviceID(), MotorAlignmentValue.Opposed));
        voltageOut = new VoltageOut(0.0).withEnableFOC(true);
    }

    public void roll() {
        if (current() < ACTIVE_STATOR_LIMIT) {
            leftMotor.setControl(voltageOut.withOutput(12.0));
        } else {
            leftMotor.setControl(voltageOut.withOutput(-3.0));
        }
        SmartDashboard.putNumber("intake/roller/current", current());
        SmartDashboard.putNumber("intake/roller/speed", leftMotor.getVelocity().refresh().getValueAsDouble()*Units.metersToFeet(0.025)*Math.PI);
    }

    private Double current() {
        return leftMotor.getStatorCurrent().refresh().getValueAsDouble();
    }

    public Double getPosition(){
        return leftMotor.getPosition().refresh().getValueAsDouble();
    }

    public void stop(){
        leftMotor.stopMotor();
    }

    public void zeroSensors(){
        leftMotor.setPosition(0.0);
    }
}
