// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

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

public class Robot extends TimedRobot {
  private Command m_autonomousCommand;

  private final CommandXboxController driver;
  private final SuperStructure superStructure;
  private final SendableChooser<Command> autoChooser;

  public Robot() {
    driver = new CommandXboxController(0);
    superStructure = SuperStructure.getInstance();
    autoChooser = AutoBuilder.buildAutoChooser("1111");
    SmartDashboard.putData("Auto Mode", autoChooser);

    bindKeys();
  }

  private void bindKeys(){
    driver.a().onTrue(new InstantCommand(() -> superStructure.changeState(state.intake)));
    driver.b().onTrue(new InstantCommand(() -> superStructure.changeState(state.idle)));
    driver.rightBumper().onTrue(new InstantCommand(() -> superStructure.changeState(state.shoot))).onFalse(new InstantCommand(() -> superStructure.changeState(state.idle)));
    driver.rightTrigger().onTrue(new InstantCommand(() -> superStructure.changeState(state.shootOnTheMove))).onFalse(new InstantCommand(() -> superStructure.changeState(state.idle)));
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run();
  }

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void autonomousInit() {
    m_autonomousCommand = null;

    if (m_autonomousCommand != null) {
      CommandScheduler.getInstance().schedule(m_autonomousCommand);
    }
  }

  @Override
  public void autonomousPeriodic() {}

  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {}

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {}

  @Override
  public void simulationInit() {}

  @Override
  public void simulationPeriodic() {}
}
