// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.Joystick;

public class Motor extends SubsystemBase {
  private TalonFX normal;
  private TalonFX inverted;
  private Joystick left;
  /** Creates a new Motor. */
  public Motor() {
    normal = new TalonFX(0);
    inverted = new TalonFX(1);
    left = new Joystick(2);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    normal.set(Math.abs(left.getRawAxis(0)));
    inverted.set(-1*Math.abs(left.getRawAxis(1)));

  }
}
