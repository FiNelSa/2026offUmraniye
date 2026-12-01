// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.intake;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.lib.Subsystem;
import frc.robot.subsystems.intake.driver.Driver;
import frc.robot.subsystems.intake.driver.DriverConstants;
import frc.robot.subsystems.intake.roller.Roller;

public class IntakeSubsystem extends Subsystem {

  private static IntakeSubsystem instance;

  public static IntakeSubsystem getInstance() {
    if (instance == null)
      instance = new IntakeSubsystem();
    return instance;
  }

  public enum state {
    close(0),
    intaking(1),
    shooting(2);

    public final int stateNum;

    state(int stateNum) {
      this.stateNum = stateNum;
    }
  }

  private state currentState = state.close;

  public void changeState(state newState) {
    if (this.currentState == newState)
      return;
    methods[currentState.stateNum][2].run();
    currentState = newState;
    methods[currentState.stateNum][0].run();
    super.activeStatePeriodic = methods[newState.stateNum][1];
  }

  private final Driver driver;
  private final Roller roller;

  public Runnable[][] methods = {
      {//Close
          () -> closeI(),
          () -> driveIntake(),
          () -> stop()
      },
      {//Intaking
          () -> intakeI(),
          () -> intakeP(),
          () -> stop()
      },
      {//Shooting
          () -> emptyMethod(),
          () -> shootP(),
          () -> stop()
      },
  };

  public IntakeSubsystem() {
    driver = Driver.getInstance();
    roller = Roller.getInstance();
    zeroSensors();
  }

  @Override
  public void writePeriodicOutputs(){
    SmartDashboard.putNumber("intake/driver/position", driver.position());
    if(driver.isReady()) rollIntake();
  }

  private void closeI(){
    setTarget(DriverConstants.HALF_OPEN_INDEX);
    roller.stop();
    driveIntake();
  }

  private void intakeI(){
    setTarget(DriverConstants.OPEN_INDEX);
    driveIntake();
  }

  private void intakeP(){
    driveIntake();
  }

  private void shootP(){
    driver.shake();
  }

  private void setTarget(int index){
    driver.setIndex(index);
  }

  private void driveIntake(){
    driver.drive2Target();
  }

  private void rollIntake(){
    roller.roll();
  }

  @Override
  public void stop(){
    driver.stop();
    roller.stop();
  }

  @Override
  public void zeroSensors(){
    driver.zeroSensors();
    roller.zeroSensors();
  }
}
