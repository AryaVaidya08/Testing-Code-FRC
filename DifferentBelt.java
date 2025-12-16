// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;
import frc.robot.subsystems.Belt;

import edu.wpi.first.wpilibj2.command.Command;
import static frc.robot.Robot.belt;

/** An example command that uses an example subsystem. */
public class DifferentBelt extends Command {
  private double goal1;
  private double goal2;

  public DifferentBelt(double goal1, double goal2) {
    this.goal1 = goal1;
    this.goal2 = goal2;
    addRequirements(belt);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    belt.moveMotor1(goal1);
    belt.moveMotor2(goal2);
  }

  
  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
  }

}
