// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.StatusSignal;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.AddressableLEDBuffer;
import edu.wpi.first.wpilibj.DigitalInput;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class shooter extends SubsystemBase {
  /** Creates a new shooter. */
  AddressableLEDBuffer buffer;
  DigitalInput inputSensor;
  TalonFX motor1;
  TalonFX motor2;
  boolean toShoot;
  public shooter() {
   buffer = new AddressableLEDBuffer(2);
   inputSensor = new DigitalInput(1);
   toShoot = false;
   motor1 = new TalonFX(3);
   motor2 = new TalonFX(4);

  }
  public boolean getToShoot(){
    return toShoot;
  }
  public void setSpeed(double speed1, double speed2){
    motor1.set(speed1);
    motor2.set(speed2);
  }
  public void seeObject(){
    if(inputSensor.get()){
      toShoot = true;
    }
  }
  public void changeLED(boolean ifGreen){
      if(ifGreen){
        for(int i = 0; i < buffer.getLength(); i++){
          buffer.setRGB(i, 255, 0, 0);
        }
      }
      else{
        for(int i = 0; i < buffer.getLength(); i++){
          buffer.setRGB(i, 0, 255, 0);
        }
      }
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    seeObject();
  }
}
