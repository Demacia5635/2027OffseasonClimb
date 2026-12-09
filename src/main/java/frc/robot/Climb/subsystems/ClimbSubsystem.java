// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Climb.subsystems;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.demacia.utils.chassis.Chassis;
import frc.demacia.utils.log.Log;
import frc.demacia.utils.motors.TalonFXMotor;
import frc.demacia.utils.sensors.LimitSwitch;
import frc.demacia.utils.sensors.Pigeon;
import frc.robot.Climb.commands.ClimbCalibrationCommand;
import frc.robot.Climb.constants.ClimbConstants;
import frc.robot.Climb.constants.ClimbConstants.ClimbState;
import frc.robot.Climb.commands.ClimbCommand;

public class ClimbSubsystem extends SubsystemBase {
  /** Creates a new ClimbSubsystem. */

  private final TalonFXMotor leftMotor;
  // private final TalonFXMotor rightMotor;
  private final LimitSwitch bottomLeftSwitch;
  private final LimitSwitch topLeftSwitch;
  // private final LimitSwitch rightSwitch;
  // private final Pigeon gyro;
  private boolean leftCalibrated;
  private boolean rightCalibrated;
  private boolean leftPulledMore;
  private boolean rightPulledMore;
  private double wantedLeftPosition = 0;
  private double wantedRightPosition = 0;
  private double wantedLeftDuty = 0;
  private double wantedRightDuty = 0;
  private ClimbState state = ClimbState.IDLE;
  private final SendableChooser<ClimbState> stateChooser = new SendableChooser<>();
  public static ClimbSubsystem instance;

  public ClimbSubsystem() {
    leftMotor = new TalonFXMotor(ClimbConstants.LEFT_MOTOR_CONFIG);
    // rightMotor = new TalonFXMotor(ClimbConstants.RIGHT_MOTOR_CONFIG);
    bottomLeftSwitch = new LimitSwitch(ClimbConstants.BOTTOM_LEFT_SWITCH_CONFIG);
    topLeftSwitch = new LimitSwitch(ClimbConstants.TOP_LEFT_SWITCH_CONFIG);
    // topRightSwitch = new LimitSwitch(ClimbConstants.TOP_RIGHT_SWITCH_CONFIG);
    // bottomRightSwitch = new LimitSwitch(ClimbConstants.BOTTOM_RIGHT_SWITCH_CONFIG);
    // gyro = Chassis.getInstance().getGyro();
    SmartDashboard.putData("Climb Subsystem", this);
    SmartDashboard.putData("Climb Calibration Command", new ClimbCalibrationCommand(this));
    // SmartDashboard.putData("Climb Command", new ClimbCommand().onlyIf(ClimbSubsystem.getInstance()::isCalibrated));
    SmartDashboard.putData("Climb Command", new ClimbCommand(this).onlyIf(this::isLeftCalibrated));

    addSendableChooser();
    Log.putData("State", ()-> getState());
  }

  public static ClimbSubsystem getInstance() {
    if(instance == null) {
      instance = new ClimbSubsystem();
    }
    return instance;
  }

  public void stop() {
    leftMotor.stop();
    // rightMotor.stop();
  }

  public void stopLeft() {
    leftMotor.stop();
  }

  // public void stopRight() {
  //   rightMotor.stop();
  // }

  public void resetCalibration() {
    leftCalibrated = false;
    rightCalibrated = false;
  }

  // public boolean isRightClosed() {
  //   return bottomRightSwitch.get();
  // }

  public boolean isLeftClosed() {
    return bottomLeftSwitch.get();
  }

  public boolean isLeftOpen() {
    return topLeftSwitch.get();
  }

  public void setLeftCalibrated() {
    leftMotor.setEncoderPosition(0);
    leftCalibrated = true;
  }

  // public void setRightCalibrated() {
  //   rightMotor.setEncoderPosition(0.0);
  //   rightCalibrated = true;
  // }

  public boolean isLeftCalibrated() {
    return leftCalibrated;
  }

  public boolean isRightCalibrated() {
    return rightCalibrated;
  }

  public boolean isCalibrated() {
    return leftCalibrated && rightCalibrated;
  }

  // public double getRightPosition() {
  //   return rightMotor.getCurrentPosition();
  // }

  public double getLeftPosition() {
    return leftMotor.getCurrentPosition();
  }

  // public void setRightDuty(double duty) {
  //   rightMotor.setDuty(duty);
  // }

  public void setLeftDuty(double duty) {
    double position = getLeftPosition();
    boolean pastTop = isLeftCalibrated() && position >= ClimbConstants.OPEN_POSITION;
    boolean pastBottom = isLeftCalibrated() && position <= ClimbConstants.CLOSED_POSITION;
    if((duty > 0 && (pastTop || isLeftOpen())) || (duty < 0 && (pastBottom || isLeftClosed()))) {
      stopLeft();
      return;
    }
    leftMotor.setDuty(duty);
  }

  // public double getRoll() {
  //   return gyro.getCurrentRoll();
  // }

  public void setLeftPosition(double position) {
    position = MathUtil.clamp(position, 0, ClimbConstants.OPEN_POSITION);
    // double currentPosition = getLeftPosition();
    // if((position >= currentPosition && isLeftOpen()) || position <= currentPosition && isLeftClosed()){
    //   stopLeft();
    //   return;
    // }
    Log.log("Should be moving to " + position);
    leftMotor.setPositionVoltage(position);
  }

  // public void setRightPosition(double position) {
  //   position = MathUtil.clamp(position, 0, ClimbConstants.OPEN_POSITION);
  //   rightMotor.setPositionVoltage(position);
  // }

  public boolean isLeftAtTarget(double target) {
    return Math.abs(getLeftPosition() - target) <= ClimbConstants.POSITION_TOLERANCE;
  }

  // public boolean isRightAtTarget(double target) {
  //   return Math.abs(getRightPosition() - target) <= ClimbConstants.POSITION_TOLERANCE;
  // }

  // public void climbAndBalance(double target) {
  //   double roll = Math.toRadians(getRoll());
  //   double heightDiff = ClimbConstants.ARM_SEPERATION * Math.sin(roll);
  //   if(Math.abs(roll) > ClimbConstants.BALANCE_TOLERANCE) {
  //     double step = heightDiff / 2 * ClimbConstants.BALANCE_FACTOR;
  //     balanceOffset = MathUtil.clamp(balanceOffset + step, -ClimbConstants.MAX_BALANCE_CORRECTION, ClimbConstants.MAX_BALANCE_CORRECTION);
  //   }
  //     double leftTarget = target + balanceOffset;
  //     double rightTarget = target - balanceOffset;
  //     setPosition(leftTarget, rightTarget);   
  // }

  public void resetPulledMore(){
    leftPulledMore = false;
    rightPulledMore = false;
  }

  // public void climbAndBalance(){
  //   double baseDuty = 1;
  //   double roll = getRoll();

  //   if(!leftPulledMore && !rightPulledMore && Math.abs(roll) > ClimbConstants.BALANCE_TOLERANCE){
  //     if(roll > 0){
  //       leftPulledMore = true;
  //     } else {
  //       rightPulledMore = true;
  //     }
  //   }

  //   double leftDuty = baseDuty;
  //   double rightDuty = baseDuty;

  //   double balanceAdjustment = MathUtil.clamp(roll * ClimbConstants.BALANCE_FACTOR, -ClimbConstants.MAX_BALANCE_CORRECTION, ClimbConstants.MAX_BALANCE_CORRECTION);

  //   if(leftPulledMore){
  //   rightDuty = baseDuty;
  //   leftDuty = MathUtil.clamp(baseDuty - Math.abs(balanceAdjustment), 0, 1);
  //   } else if(rightPulledMore){
  //   leftDuty = baseDuty;
  //   rightDuty = MathUtil.clamp(baseDuty - Math.abs(balanceAdjustment), 0, 1);
  //   }
  //   setLeftDuty(leftDuty);
  //   setRightDuty(rightDuty);
  // }

  // public boolean isBalanced() {
  //   double roll = Math.toRadians(getRoll());
  //   return Math.abs(roll) < ClimbConstants.BALANCE_TOLERANCE;
  // }

  @Override
  public void initSendable(SendableBuilder builder) {
    super.initSendable(builder);
    builder.addDoubleProperty("Left Position", this::getLeftPosition, null);
    // builder.addDoubleProperty("Right Position", this::getRightPosition, null);
    // builder.addDoubleProperty("Roll", this::getRoll, null);
    builder.addBooleanProperty("Bottom Left Limit Switch", this::isLeftClosed, null);
    builder.addBooleanProperty("Top Left Limit Switch", this::isLeftOpen, null);
    // builder.addBooleanProperty("Right Limit Switch", this::isRightClosed, null);
    builder.addBooleanProperty("Left Calibrated", this::isLeftCalibrated, (x) -> setLeftCalibrated());
    builder.addBooleanProperty("Is Calibrated", this::isCalibrated, null);
    // builder.addBooleanProperty("Right Calibrated", this::isRightCalibrated, null);
    builder.addBooleanProperty("Reset Calibration", null, (x) -> resetCalibration());
    builder.addDoubleProperty("Wanted Left Duty", () -> wantedLeftDuty, (x) -> wantedLeftDuty = x);
    // builder.addDoubleProperty("Wanted Right Duty", () -> wantedRightDuty, (x) -> wantedRightDuty = x);
    builder.addDoubleProperty("Wanted Left Position", () -> wantedLeftPosition, (x) -> wantedLeftPosition = x);
    // builder.addDoubleProperty("Wanted Right Position", () -> wantedRightPosition, (x) -> wantedRightPosition = x);
  }

  public double getLeftWantedDuty() {
    return wantedLeftDuty;
  }

  public double getRightWantedDuty() {
    return wantedRightDuty;
  }

  public double getLeftWantedPosition() {
    return wantedLeftPosition;
  }

  public double getRightWantedPosition() {
    return wantedRightPosition;
  }

  public void setState(ClimbState newState){
    state = newState;
  }

  public ClimbState getState(){
    return state;
  }

  public void addSendableChooser() {
    stateChooser.setDefaultOption(ClimbState.IDLE.name(), ClimbState.IDLE);

    for (ClimbState climbState : ClimbState.values()) {
      if (climbState != ClimbState.IDLE) {
        stateChooser.addOption(climbState.name(), climbState);
      }
    }

    stateChooser.onChange(newState -> {
      if (newState != null) {
        this.state = newState;
      }
    });

    SmartDashboard.putData("Climb State Chooser", stateChooser);
  }

  @Override
  public void periodic() {
    ClimbState selected = stateChooser.getSelected();
    if (selected != null && selected != state) {
      state = selected;
    }
  }

}