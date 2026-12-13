// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.hood;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.SuperStructure;

/** Add your docs here. */
public class HoodSubsystem extends Subsystem {
    private static HoodSubsystem instance;

    public static HoodSubsystem getInstance() {
        if (instance == null)
            instance = new HoodSubsystem();
        return instance;
    }

    public enum state {
        idle(0),
        shooting(1);

        public final int stateNum;

        state(int stateNum) {
            this.stateNum = stateNum;
        }
    }

    private state currentState = state.idle;

    public void changeState(state newState) {
        if (this.currentState == newState)
            return;
        methods[currentState.stateNum][2].run();
        currentState = newState;
        methods[currentState.stateNum][0].run();
        super.activeStatePeriodic = methods[newState.stateNum][1];
    }

    private final TalonFX hoodMotor;
    private final MotionMagicVoltage motionOut;

    public HoodSubsystem(){
        hoodMotor = new TalonFX(HoodConstants.MOTOR_ID, "Canivore");
        hoodMotor.getConfigurator().apply(HoodConfig.Config());
        
        motionOut = new MotionMagicVoltage(0.0).withEnableFOC(true);
        zeroSensors();
    }

    @Override
    public void writePeriodicOutputs(){
        SmartDashboard.putNumber("hood/position", hoodMotor.getPosition().refresh().getValueAsDouble());
        SmartDashboard.putNumber("hood/current", hoodMotor.getStatorCurrent().refresh().getValueAsDouble());
    }

    public Runnable[][] methods = {
            { // Idle
                    () -> idleI(),
                    () -> idleI(),
                    () -> stop()
            },
            { // Shooting
                    () -> shootP(),
                    () -> shootP(),
                    () -> stop()
            }
    };
    
    private void idleI(){
        driveHood(0.0);
    }

    private void shootP(){
        driveHood(calculatePosition());
    }

    private Double calculatePosition(){
        Double setpoint = HoodConstants.HoodMaps[SuperStructure.getInstance().getArea()].get(SuperStructure.getInstance().getNorm());
        return setpoint;
    }

    private void driveHood(Double setpoint){
        hoodMotor.setControl(motionOut.withPosition(setpoint));
    }

    private Double getPosition(){
        return hoodMotor.getPosition().refresh().getValueAsDouble();
    }

    @Override
    public void stop(){
        hoodMotor.stopMotor();
    }

    @Override
    public void zeroSensors(){
        hoodMotor.setPosition(0.0);
    }

    @Override
    public Boolean isReady(){
        return Math.abs(getPosition()-calculatePosition())<0.02;
    }
}
