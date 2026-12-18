// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
//import frc.robot.subsystems.SuperStructure;

/** Add your docs here. */
public class ShooterSubsystem extends Subsystem {
    private static ShooterSubsystem instance;

    public static ShooterSubsystem getInstance() {
        if (instance == null)
            instance = new ShooterSubsystem();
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

    private final TalonFX shooter1Motor;
    private final TalonFX shooter2Motor;
    private final TalonFX shooter3Motor;

    private final VelocityVoltage velocity;

    private Double desiredRPM = 0.0;

    public ShooterSubsystem() {
        shooter1Motor = new TalonFX(ShooterConstants.MOTOR_ID1, "Canivore");
        shooter2Motor = new TalonFX(ShooterConstants.MOTOR_ID2, "Canivore");
        shooter3Motor = new TalonFX(ShooterConstants.MOTOR_ID3, "Canivore");

        shooter1Motor.getConfigurator().apply(ShooterConfig.config());
        shooter2Motor.getConfigurator().apply(ShooterConfig.config());
        shooter3Motor.getConfigurator().apply(ShooterConfig.config());

        velocity = new VelocityVoltage(0.0).withEnableFOC(true);

        zeroSensors();
        super.activeStatePeriodic = methods[currentState.stateNum][1];
    }

    @Override
    public void writePeriodicOutputs() {
        SmartDashboard.putNumber("shooter/rpm", getRPM() * 60.0);
        SmartDashboard.putNumber("shooter/des rpm", desiredRPM * 60.0);
        SmartDashboard.putNumber("shooter/current", shooter3Motor.getStatorCurrent().refresh().getValueAsDouble());
    }

    public Runnable[][] methods = {
            { // Idle
                    () -> stop(),
                    () -> emptyMethod(),
                    () -> stop()
            },
            { // Shooting
                    () -> shoot(),
                    () -> shoot(),
                    () -> stop()
            }

    };

    private void shoot() {
        /*desiredRPM = ShooterConstants.RPMMaps[SuperStructure.getInstance().getArea()]
                .get(SuperStructure.getInstance().getNorm());*/
        desiredRPM = 30.0;
        revUp(desiredRPM);
        //SmartDashboard.putNumber("shooter/rpm", getSpeed() * 60.0);
    }

    private void revUp(Double rpm) {
        shooter1Motor.setControl(velocity.withVelocity(rpm));
        shooter2Motor.setControl(velocity.withVelocity(rpm));
        shooter3Motor.setControl(velocity.withVelocity(-rpm));
    }

    public Double getRPM() {
        return -shooter3Motor.getVelocity().refresh().getValueAsDouble();
    }

    public Double getDesRpm(){
        return desiredRPM;
    }

    @Override
    public void stop() {
        shooter1Motor.stopMotor();
        shooter2Motor.stopMotor();
        shooter3Motor.stopMotor();
    }

    @Override
    public void zeroSensors() {
        shooter1Motor.setPosition(0.0);
    }

    @Override 
    public Boolean isReady(){
        return Math.abs(getRPM()-getDesRpm())<5.0;
    }
}
