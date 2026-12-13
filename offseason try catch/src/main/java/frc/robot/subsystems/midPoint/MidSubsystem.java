// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.midPoint;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
//import frc.robot.subsystems.hood.HoodSubsystem;
//import frc.robot.subsystems.shooter.ShooterSubsystem;
//import frc.robot.subsystems.turret.TurretSubsystem;

/** Add your docs here. */
public class MidSubsystem extends Subsystem {
    private static MidSubsystem instance;

    public static MidSubsystem getInstance() {
        if (instance == null)
            instance = new MidSubsystem();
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

    private final TalonFX indexerMotor;
    private final TalonFX feederLMotor;
    private final TalonFX feederRMotor;

    private final VoltageOut voltageOut;
    private final VoltageOut fVoltageOut;

    public MidSubsystem() {
        indexerMotor = new TalonFX(MidConstants.INDEXER_ID);
        feederLMotor = new TalonFX(MidConstants.FEEDER_L_ID, "Canivore");
        feederRMotor = new TalonFX(MidConstants.FEEDER_R_ID, "Canivore");

        indexerMotor.getConfigurator().apply(MidConfig.indexerConfig());
        feederLMotor.getConfigurator().apply(MidConfig.feederConfig());
        feederRMotor.getConfigurator().apply(MidConfig.feederConfig());

        feederRMotor.setControl(new Follower(feederLMotor.getDeviceID(), MotorAlignmentValue.Opposed));

        voltageOut = new VoltageOut(0.0).withEnableFOC(true);
        fVoltageOut = new VoltageOut(0.0).withEnableFOC(true);

        zeroSensors();
    }

    @Override
    public void writePeriodicOutputs() {
        SmartDashboard.putNumber("feeder/current", feederLMotor.getStatorCurrent().refresh().getValueAsDouble());
        SmartDashboard.putNumber("indexer/current", indexerMotor.getStatorCurrent().refresh().getValueAsDouble());
    }

    public Runnable[][] methods = {
            { // Idle
                    () -> neutralFeed(),
                    () -> neutralFeed(),
                    () -> stop()
            },
            { // Shooting
                    () -> feed(),
                    () -> feed(),
                    () -> stop()
            }
    };

    private void neutralFeed() {
        feederLMotor.setControl(fVoltageOut.withOutput(3.0));
    }

    private void feed() {
        //if (ShooterSubsystem.getInstance().isReady() && TurretSubsystem.getInstance().isReady() && HoodSubsystem.getInstance().isReady()) 
            setVoltage(10.0, 10.0);
        
    }

    private void setVoltage(Double indexerV, Double feederV) {
        //indexerMotor.setControl(voltageOut.withOutput(indexerV));
        feederLMotor.setControl(fVoltageOut.withOutput(feederV));
    }

    @Override
    public void stop() {
        indexerMotor.stopMotor();
        feederLMotor.stopMotor();
    }

    @Override
    public void zeroSensors() {
        indexerMotor.setPosition(0.0);
        feederLMotor.setPosition(0.0);
    }
}
