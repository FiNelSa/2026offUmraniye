// TurretSubsystem.java
// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.turret;

import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Transform2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.SuperStructure;

/** Add your docs here. */
public class TurretSubsystem extends Subsystem {

    private static TurretSubsystem instance;

    public static TurretSubsystem getInstance() {
        if (instance == null)
            instance = new TurretSubsystem();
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

    private final TalonFX turretMotor;
    private final MotionMagicVoltage motionOut;

    private int area = 0;

    public TurretSubsystem() {
        turretMotor = new TalonFX(0);
        turretMotor.getConfigurator().apply(TurretConfig.config());

        motionOut = new MotionMagicVoltage(0.0).withEnableFOC(true);

        zeroSensors();
    }

    public Runnable[][] methods = {
            { // Idle
                    () -> stop(),
                    () -> emptyMethod(),
                    () -> stop()
            },
            { // Shooting
                    () -> shootingP(),
                    () -> shootingP(),
                    () -> stop()
            }
    };

    private void shootingP() {
        turn2Target(calculateTarget());
    }

    private Translation2d calculateTarget() {
        Translation2d target = SuperStructure.getInstance().teamTargets[SuperStructure.getInstance().getArea()];
        Translation2d relativeTarget = target.minus(getTurretPose().getTranslation());
        relativeTarget.minus(
                new Translation2d(/* TODO */).times(TurretConstants.TimeMaps[area].get(relativeTarget.getNorm())));// !TO DOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
        SuperStructure.getInstance().setNorm(relativeTarget.getNorm());
        SmartDashboard.putNumber("turret/norm", relativeTarget.getNorm());
        return relativeTarget;
    }

    private void turn2Target(Translation2d target) {
        Double error = Math.atan2(target.getY(), target.getX());
        error = MathUtil.inputModulus(error, -180.0, 180);

        setTurret(error);
    }

    private void setTurret(Double position) {
        turretMotor.setControl(motionOut.withPosition(position));
    }

    public Rotation2d getTurretRotation() {
        return Rotation2d.fromRotations(turretMotor.getPosition().getValueAsDouble());
    }

    public Pose2d getTurretPose() {
        Pose2d robotPose = new Pose2d(0, 0, Rotation2d.kZero);//! TO DOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
        Pose2d turretPose = robotPose.transformBy(new Transform2d(TurretConstants.TURRET_OFFSET, getTurretRotation()));

        return turretPose;
    }

    @Override
    public void stop(){
        turretMotor.stopMotor();
    }

    @Override
    public void zeroSensors(){
        turretMotor.setPosition(0.0);
    }
}