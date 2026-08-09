// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.controls.DutyCycleOut;
import frc.robot.Constants;

public class FalconFXMotor extends SubsystemBase {
  private final TalonFX falconMotor = new TalonFX(Constants.FALCON_14);
  private final DutyCycleOut dutyCycle = new DutyCycleOut(0);

  /** Creates a new FalconFXMotor. */
  public FalconFXMotor() {
    falconMotor.setInverted(false);
  }
  public void setPower(double power) {
    falconMotor.setControl(dutyCycle.withOutput(power));
  }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
  public void stop() {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'stop'");
  }
}
