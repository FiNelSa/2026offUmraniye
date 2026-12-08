// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake.driver;

import static frc.robot.subsystems.intake.driver.DriverConstants.*;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

/** Add your docs here. */
public class Driver {
    private static Driver instance;

    public static Driver getInstance() {
        if (instance == null)
            instance = new Driver();
        return instance;
    }

    private final TalonFX leftMotor;
    private final TalonFX rightMotor;
    private final MotionMagicVoltage motionOut;

    public Driver() {
        leftMotor = new TalonFX(MOTORL_ID, "rio");
        rightMotor = new TalonFX(MOTORR_ID, "rio");

        leftMotor.getConfigurator().apply(DriverConfig.config());
        rightMotor.getConfigurator().apply(DriverConfig.config());

        rightMotor.setControl(new Follower(leftMotor.getDeviceID(), MotorAlignmentValue.Opposed));
        motionOut = new MotionMagicVoltage(0.0).withEnableFOC(true);
    }

    private int index = 0;

    public void setIndex(int index) {
        this.index = index;
    }

    public void drive2Target() {
        boolean underLimit = true;
        if (ACTIVE_STATOR_LIMIT < current())
            underLimit = false;
        if (index == OPEN_INDEX) {
            if (underLimit)
                drive();
            else
                drive(SETPOINTS[CLOSE_INDEX]);
        } else if (index == HALF_OPEN_INDEX) {
            if (underLimit) {
                drive();
            } else {
                if (SETPOINTS[index] < position())
                    drive(SETPOINTS[OPEN_INDEX]);
                else
                    drive(SETPOINTS[CLOSE_INDEX]);
            }
        } else if (index == LOWEST_SHAKE_POINT_INDEX) {
            if (underLimit)
                drive();
            else
                drive(SETPOINTS[HALF_OPEN_INDEX]);
        } else {
            if (underLimit)
                drive();
            else
                drive(SETPOINTS[OPEN_INDEX]);
        }
    }

    public void shake(){
        if (position() < SETPOINTS[LOWEST_SHAKE_POINT_INDEX] + 0.2 && index == LOWEST_SHAKE_POINT_INDEX) {
            index = HALF_OPEN_INDEX;
        } else if (position() > SETPOINTS[HALF_OPEN_INDEX] - 0.2 && index == HALF_OPEN_INDEX) {
            index = LOWEST_SHAKE_POINT_INDEX;
        }
        drive2Target();
    }

    public void drive() {
        leftMotor.setControl(motionOut.withPosition(SETPOINTS[index]));
    }

    public void drive(Double position) {
        leftMotor.setControl(motionOut.withPosition(position));
    }

    public void writeLogs(){
        SmartDashboard.putNumber("intake/driver/position", position());
        SmartDashboard.putNumber("intake/driver/current", current());
    }

    private Double current() {
        return leftMotor.getStatorCurrent().refresh().getValueAsDouble();
    }

    public Double position() {
        return leftMotor.getPosition().refresh().getValueAsDouble();
    }

    public Boolean isReady(){
        return SETPOINTS[ROLLING_START_INDEX]<position();
    }

    public void stop(){
        leftMotor.stopMotor();
    }

    public void zeroSensors(){
        leftMotor.setPosition(0.0);
    }
}
