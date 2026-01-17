// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.smartdashboard.Mechanism2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismLigament2d;
import edu.wpi.first.wpilibj.smartdashboard.MechanismRoot2d;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Mech2D extends SubsystemBase {
  private Mechanism2d mech;
  private MechanismRoot2d armRoot;
  private MechanismLigament2d arm;
  private Joystick joystick;
  /** Creates a new Mech2D. */
  public Mech2D() {
    mech = new Mechanism2d(16, 17);
    armRoot = mech.getRoot("root", 3, 4);
    arm = armRoot.append(new MechanismLigament2d("arm", 6, 90));
    joystick = new Joystick(0);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    changeArm();
    
    
  }
  public Mechanism2d getMech(){
    return mech;
  }
  public void changeArm(){
    arm.setLength(joystick.getRawAxis(0)+ arm.getLength());
    arm.setLength(arm.getLength()- joystick.getRawAxis(1));
    /*else if(joystick.getRawAxis(1) > 0){
      arm.setLength(arm.getLength() - 0.3);
    }*/

  }
  
}
