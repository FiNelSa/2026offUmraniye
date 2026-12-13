// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.DriverStation.Alliance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.Constants;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.drive.CommandSwerveDrivetrain;
import frc.robot.subsystems.hood.HoodSubsystem;
import frc.robot.subsystems.intake.IntakeSubsystem;
import frc.robot.subsystems.midPoint.MidSubsystem;
import frc.robot.subsystems.shooter.ShooterSubsystem;
import frc.robot.subsystems.turret.TurretSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class SuperStructure extends Subsystem {

  private static SuperStructure instance;

  private final HoodSubsystem hoodSubsystem = HoodSubsystem.getInstance();
  private final IntakeSubsystem intakeSubsystem = IntakeSubsystem.getInstance();
  private final MidSubsystem midSubsystem = MidSubsystem.getInstance();
  private final ShooterSubsystem shooterSubsystem = ShooterSubsystem.getInstance();
  private final TurretSubsystem turretSubsystem = TurretSubsystem.getInstance();

  public static SuperStructure getInstance() {
    if (instance == null)
      instance = new SuperStructure();
    return instance;
  }

  public enum state {
    idle(0),
    intake(1),
    shoot(2),
    shootOnTheMove(3);

    public final int stateNum;

    state(int stateNum) {
      this.stateNum = stateNum;
    }
  }

  private state currentState = state.idle;

  public void changeState(state newState) {
    if (this.currentState == newState)
      return;
    currentState = newState;
    methods[currentState.stateNum].run();
    SmartDashboard.putNumber("ActiveState", currentState.stateNum);
  }

  public state getState() {
    return currentState;
  }

  private Double norm = 0.0;
  public Translation2d[] teamTargets;
  public Translation2d[] teamBorders;

  public SuperStructure() {
    setTeamValues();
  }

  @Override
  public void writePeriodicOutputs(){
    SmartDashboard.putNumber("State", currentState.stateNum);
  }

  @Override
  public void periodic() {

  }

  private final Runnable[] methods = {
      () -> idleIMethods(),
      () -> intakingIMethods(),
      () -> shootingIMethods(),
      () -> shootingOnTheMoveIMethods()
  };

  private void idleIMethods() {
    changeSubsystemStates(
        HoodSubsystem.state.idle,
        IntakeSubsystem.state.close,
        MidSubsystem.state.idle,
        ShooterSubsystem.state.idle,
        TurretSubsystem.state.idle);
  }

  private void intakingIMethods() {
    changeSubsystemStates(
        HoodSubsystem.state.idle,
        IntakeSubsystem.state.intaking,
        MidSubsystem.state.idle,
        ShooterSubsystem.state.idle,
        TurretSubsystem.state.idle);
  }

  private void shootingIMethods() {
    changeSubsystemStates(
        HoodSubsystem.state.shooting,
        IntakeSubsystem.state.shooting,
        MidSubsystem.state.shooting,
        ShooterSubsystem.state.shooting,
        TurretSubsystem.state.shooting);
  }

  private void shootingOnTheMoveIMethods() {
    changeSubsystemStates(
        HoodSubsystem.state.shooting,
        IntakeSubsystem.state.intaking,
        MidSubsystem.state.shooting,
        ShooterSubsystem.state.shooting,
        TurretSubsystem.state.shooting);
  }

  private void changeSubsystemStates(
      HoodSubsystem.state hoodState,
      IntakeSubsystem.state intakeState,
      MidSubsystem.state midState,
      ShooterSubsystem.state shooterState,
      TurretSubsystem.state turretState) {
    hoodSubsystem.changeState(hoodState);
    intakeSubsystem.changeState(intakeState);
    midSubsystem.changeState(midState);
    shooterSubsystem.changeState(shooterState);
    turretSubsystem.changeState(turretState);
  }

  public void setNorm(Double norm) {
    this.norm = norm;
  }

  public int getArea() {
    int area = CommandSwerveDrivetrain.getSwerve().calculateArea();
    SmartDashboard.putNumber("area", area);
    return area;
  }

  public Double getNorm() {
    return norm;
  }

  private void setTeamValues() {
    if (DriverStation.getAlliance().get() == Alliance.Red) {
      teamTargets = Constants.FieldConstants.RED_TARGETS;
      teamBorders = Constants.FieldConstants.RED_AREA_BORDERS;
    } else {
      teamTargets = Constants.FieldConstants.BLUE_TARGETS;
      teamBorders = Constants.FieldConstants.RED_AREA_BORDERS;
    }
  }
}