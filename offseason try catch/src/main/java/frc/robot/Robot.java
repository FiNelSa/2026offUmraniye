// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import static edu.wpi.first.units.Units.MetersPerSecond;
import static edu.wpi.first.units.Units.RadiansPerSecond;
import static edu.wpi.first.units.Units.RotationsPerSecond;

import com.ctre.phoenix6.swerve.SwerveModule.DriveRequestType;
import com.ctre.phoenix6.swerve.SwerveRequest;
import com.pathplanner.lib.auto.AutoBuilder;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.SuperStructure;
import frc.robot.subsystems.SuperStructure.state;
import frc.robot.subsystems.drive.CommandSwerveDrivetrain;
import frc.robot.subsystems.drive.generated.TunerConstants;
import frc.robot.subsystems.hood.HoodSubsystem;

public class Robot extends TimedRobot {
  private double MaxSpeed = 1.0 * TunerConstants.kSpeedAt12Volts.in(MetersPerSecond); // kSpeedAt12Volts desired top
                                                                                      // speed
  private double MaxAngularRate = RotationsPerSecond.of(0.75).in(RadiansPerSecond); // 3/4 of a rotation per second max
                                                                                    // angular velocity

  private double SHOOTING_SPEED_SCALE = 0.4;
  private double SLOW_MODE_SCALE = 0.3;

  /* Setting up bindings for necessary control of the swerve drive platform */
  private final SwerveRequest.FieldCentric drive = new SwerveRequest.FieldCentric()
      .withDeadband(MaxSpeed * 0.1).withRotationalDeadband(MaxAngularRate * 0.1) // Add a 10% deadband
      .withDriveRequestType(DriveRequestType.OpenLoopVoltage); // Use open-loop control for drive motors
  private final SwerveRequest.SwerveDriveBrake brake = new SwerveRequest.SwerveDriveBrake();

  private final Telemetry logger = new Telemetry(MaxSpeed);

  public final CommandSwerveDrivetrain drivetrain = TunerConstants.createDrivetrain();
  private Command m_autonomousCommand;

  private final CommandXboxController driver;
  private final SuperStructure superStructure = SuperStructure.getInstance();
  private final SendableChooser<Command> autoChooser;

  public Robot() {
    driver = new CommandXboxController(0);
    autoChooser = AutoBuilder.buildAutoChooser("1111");
    SmartDashboard.putData("Auto Mode", autoChooser);

    bindKeys();
  }

  private void bindKeys() {

    driver.a().onTrue(new InstantCommand(() -> superStructure.changeState(state.intake)));
    driver.b().onTrue(new InstantCommand(() -> superStructure.changeState(state.idle)));

    driver.rightBumper().onTrue(new InstantCommand(() -> superStructure.changeState(state.shoot)));
    driver.rightTrigger().onTrue(new InstantCommand(() -> superStructure.changeState(state.shootOnTheMove)));

    driver.y().onTrue(new InstantCommand(()-> HoodSubsystem.getInstance().setHood(true)));
    driver.x().onTrue(new InstantCommand(()-> HoodSubsystem.getInstance().setHood(false)));

    drivetrain.setDefaultCommand(
        drivetrain.applyRequest(this::driverRequest));
        
    drivetrain.registerTelemetry(logger::telemeterize);
  }

  private SwerveRequest driverRequest() {
    var currentState = SuperStructure.getInstance().getState();
    //if (currentState == state.shoot || driver.x().getAsBoolean())
      //return brake;

    double scale = 1.0;
    if (currentState == state.shootOnTheMove)
      scale = Math.min(scale, SHOOTING_SPEED_SCALE);
    if (driver.rightTrigger().getAsBoolean())
      scale = Math.min(scale, SLOW_MODE_SCALE);

    double speed = MaxSpeed * scale;
    double rate = MaxAngularRate * scale;
    return drive
        .withDeadband(speed * 0.1).withRotationalDeadband(rate * 0.1)
        .withVelocityX(-driver.getLeftY() * speed)
        .withVelocityY(-driver.getLeftX() * speed)
        .withRotationalRate(-driver.getRightX() * rate);
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {
  }

  @Override
  public void disabledPeriodic() {
  }

  @Override
  public void autonomousInit() {
    // m_autonomousCommand = autoChooser.getSelected();
    m_autonomousCommand = null;

    if (m_autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(m_autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {
  }

  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {
  }

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {
  }

  @Override
  public void simulationInit() {
  }

  @Override
  public void simulationPeriodic() {
  }
}
