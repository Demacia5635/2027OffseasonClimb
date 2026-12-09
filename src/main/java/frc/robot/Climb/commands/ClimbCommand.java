// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Climb.commands;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Climb.constants.ClimbConstants;
import frc.robot.Climb.constants.ClimbConstants.ClimbState;
import frc.robot.Climb.subsystems.ClimbSubsystem;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class ClimbCommand extends Command {

  private final ClimbSubsystem climbSubsystem;

  /** Creates a new ClimbCommand. */
  public ClimbCommand(ClimbSubsystem climbSubsystem) {
    this.climbSubsystem = climbSubsystem;
    addRequirements(climbSubsystem);


  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    climbSubsystem.resetPulledMore();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    switch (climbSubsystem.getState()) {
      case IDLE:
      climbSubsystem.stop();
      break;

      case PREPARE_TO_CLIMB:
        climbSubsystem.setLeftPosition(ClimbConstants.OPEN_POSITION);
        // climbSubsystem.setRightPosition(ClimbConstants.OPEN_POSITION);
        break;

      // case CLIMBING:
      //   climbSubsystem.climbAndBalance(ClimbConstants.TARGET_CLIMB_HEIGHT);
      //   if (climbSubsystem.isAtTarget(ClimbConstants.TARGET_CLIMB_HEIGHT) && climbSubsystem.isBalanced()) {
      //   }
      //   break;

      case CLIMBING:
        // if(climbSubsystem.isLeftClosed() || climbSubsystem.isRightClosed()) {
        //   climbSubsystem.stop();
        // } else {
        //   climbSubsystem.climbAndBalance();
        // }
        break;

      case GET_OFF_CLIMB:
        climbSubsystem.setLeftPosition(ClimbConstants.OPEN_POSITION);
        // climbSubsystem.setRightPosition(ClimbConstants.OPEN_POSITION);
      break;

      case CLOSED:
        climbSubsystem.setLeftPosition(ClimbConstants.CLOSED_POSITION);
        // climbSubsystem.setRightPosition(ClimbConstants.CLOSED_POSITION);
      break;
      case POSITION_TESTING:
        climbSubsystem.setLeftPosition(climbSubsystem.getLeftWantedPosition());
        // climbSubsystem.setRightPosition(climbSubsystem.getRightWantedPosition());
      break;

      case DUTY_TESTING:
        climbSubsystem.setLeftDuty(climbSubsystem.getLeftWantedDuty());
        // climbSubsystem.setRightDuty(climbSubsystem.getRightWantedDuty());
      break;

      case OPENING_TEST:
        climbSubsystem.setLeftDuty(1);
        break;

        case CLOSING_TEST:
        climbSubsystem.setLeftDuty(-1);
        break;
      default:
        climbSubsystem.setState(ClimbState.IDLE);
    }
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    climbSubsystem.stop();
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
