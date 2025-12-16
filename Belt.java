// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.commands.Death;
import edu.wpi.first.wpilibj2.command.Subsystem;

public class Belt extends SubsystemBase {
    public static TalonFX motor1;
    public static TalonFX motor2;
    public static DigitalInput isLimitswitch;
  
    public Belt() {
      motor1 = new TalonFX(20);
      motor2 = new TalonFX(21);
      isLimitswitch = new DigitalInput(6);
    } 

    public void moveMotor1(double voltage) {
      motor1.setVoltage(voltage);
    }

    public void moveMotor2(double voltage) {
      motor2.setVoltage(voltage);
    }

    public boolean getLimitSwitch() {
      return !isLimitswitch.get();
    }
    
    @Override
    public void periodic() {
      // This method will be called once per scheduler run
    }

    @Override
    public void simulationPeriodic() {
      // This method will be called once per scheduler run during simulation
    }
}
