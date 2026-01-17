// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class drivetrain extends SubsystemBase {
  /** Creates a new drivetrain. */
  TalonFX left = new TalonFX(1);
  TalonFX right = new TalonFX(2);
  public drivetrain() {}

  public void speedSetter(double yAxis, double xAxis){
    left.set(yAxis + xAxis);
    right.set(yAxis - xAxis);
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
