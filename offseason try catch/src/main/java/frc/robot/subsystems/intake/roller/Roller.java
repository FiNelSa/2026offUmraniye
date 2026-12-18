// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake.roller;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.math.filter.Debouncer;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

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

    private final Timer jamTimer;

    public Roller() {
        leftMotor = new TalonFX(RollerConstants.L_MOTOR_ID, "Canivore");
        rightMotor = new TalonFX(RollerConstants.R_MOTOR_ID, "Canivore");

        leftMotor.getConfigurator().apply(RollerConfig.config());
        rightMotor.getConfigurator().apply(RollerConfig.config());

        rightMotor.setControl(new Follower(leftMotor.getDeviceID(), MotorAlignmentValue.Opposed));
        voltageOut = new VoltageOut(0.0).withEnableFOC(true);

        jamTimer = new Timer();
        jamTimer.stop();
        jamTimer.reset();
    }

    private final Debouncer jamDebouncer = new Debouncer(1.0, Debouncer.DebounceType.kRising);
    private final Timer unjamTimer = new Timer();
    private boolean jammed = false;

    public void roll() {
        if (jamDebouncer.calculate(!jammed && current() > RollerConstants.ACTIVE_STATOR_LIMIT)) {
            jammed = true;
            unjamTimer.restart();
        }

        if (jammed && unjamTimer.hasElapsed(RollerConstants.ACTIVE_STATOR_LIMIT)) {
            jammed = false;
        }

        leftMotor.setControl(voltageOut.withOutput(jammed ? -10.0 : 10.0));
    }

    public void stop() {
        jammed = false;
        jamDebouncer.calculate(false); // clear pending detection
        leftMotor.stopMotor();
    }

    public void writeLogs() {
        SmartDashboard.putNumber("intake/roller/current", current());
        SmartDashboard.putNumber("intake/roller/speed", leftMotor.getVelocity().refresh().getValueAsDouble());
    }

    private Double current() {
        return leftMotor.getStatorCurrent().refresh().getValueAsDouble();
    }

    public Double getPosition() {
        return leftMotor.getPosition().refresh().getValueAsDouble();
    }

    public void zeroSensors() {
        leftMotor.setPosition(0.0);
    }
}
