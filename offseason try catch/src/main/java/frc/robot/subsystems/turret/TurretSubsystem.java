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
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.networktables.StructPublisher;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.SuperStructure;
import frc.robot.subsystems.drive.CommandSwerveDrivetrain;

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

    private final StructPublisher<Pose2d> posePublisher = NetworkTableInstance.getDefault()
        .getStructTopic("turret/turret pose", Pose2d.struct)
        .publish();

    private final TalonFX turretMotor;
    private final MotionMagicVoltage motionOut;

    private Double error = 0.0;

    public TurretSubsystem() {
        turretMotor = new TalonFX(TurretConstants.MOTOR_ID, "Canivore");
        turretMotor.getConfigurator().apply(TurretConfig.config());

        motionOut = new MotionMagicVoltage(0.0).withEnableFOC(true);

        zeroSensors();
    }

    @Override
    public void writePeriodicOutputs(){
        SmartDashboard.putNumber("turret/position", turretMotor.getPosition().refresh().getValueAsDouble());
        SmartDashboard.putNumber("turret/norm", calculateTarget().getNorm());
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

        ChassisSpeeds speeds = CommandSwerveDrivetrain.getSwerve().getSpeeds();

        relativeTarget.minus(
                new Translation2d(speeds.vxMetersPerSecond, speeds.vyMetersPerSecond).times(TurretConstants.TimeMaps[SuperStructure.getInstance().getArea()].get(relativeTarget.getNorm())));
        SuperStructure.getInstance().setNorm(relativeTarget.getNorm());
        return relativeTarget;
    }

    private void turn2Target(Translation2d target) {
        error = Math.atan2(target.getY(), target.getX());
        error = MathUtil.inputModulus(error, -180.0, 180);

        setTurret(error/360.0);
    }

    private void setTurret(Double position) {
        turretMotor.setControl(motionOut.withPosition(position));
    }

    public Rotation2d getTurretRotation() {
        return Rotation2d.fromRotations(turretMotor.getPosition().getValueAsDouble());
    }

    public Pose2d getTurretPose() {
        Pose2d turretPose = CommandSwerveDrivetrain.getSwerve().getPose().transformBy(new Transform2d(TurretConstants.TURRET_OFFSET, getTurretRotation()));
        posePublisher.set(turretPose);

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

    @Override
    public Boolean isReady(){
        return Math.abs(error)<10.0;
    }
}