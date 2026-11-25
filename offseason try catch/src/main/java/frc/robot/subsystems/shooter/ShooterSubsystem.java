// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.shooter;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.MotionMagicVelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.SuperStructure;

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

    private final MotionMagicVelocityVoltage velocityOut;

    public ShooterSubsystem() {
        shooter1Motor = new TalonFX(0);
        shooter2Motor = new TalonFX(0);
        shooter3Motor = new TalonFX(0);

        shooter1Motor.getConfigurator().apply(ShooterConfig.config());
        shooter2Motor.getConfigurator().apply(ShooterConfig.config());
        shooter3Motor.getConfigurator().apply(ShooterConfig.config());

        shooter2Motor.setControl(new Follower(shooter1Motor.getDeviceID(), MotorAlignmentValue.Aligned));
        shooter3Motor.setControl(new Follower(shooter1Motor.getDeviceID(), MotorAlignmentValue.Opposed));

        velocityOut = new MotionMagicVelocityVoltage(0.0).withEnableFOC(true);

        zeroSensors();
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
        shooter1Motor.setControl(
                velocityOut.withVelocity(
                        ShooterConstants.RPMMaps[SuperStructure.getInstance().getArea()]
                                .get(SuperStructure.getInstance().getNorm()) / 60.0));
        SmartDashboard.putNumber("shooter/rpm", getSpeed() * 60.0);
    }

    public Double getSpeed() {
        return shooter1Motor.getVelocity().refresh().getValueAsDouble();
    }

    @Override
    public void stop() {
        shooter1Motor.stopMotor();
    }

    @Override
    public void zeroSensors(){
        shooter1Motor.setPosition(0.0);
    }
}
