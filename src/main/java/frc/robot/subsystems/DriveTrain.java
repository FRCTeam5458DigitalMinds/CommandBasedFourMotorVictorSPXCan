// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
//import edu.wpi.first.wpilibj.motorcontrol.Spark;
//import edu.wpi.first.wpilibj.motorcontrol.VictorSP;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class DriveTrain extends SubsystemBase {

  WPI_VictorSPX leftSideFront;
  WPI_VictorSPX leftSideBack;
  WPI_VictorSPX rightSideFront;
  WPI_VictorSPX rightSideBack;


  DifferentialDrive drive;

  // Creates a new DriveTrain.

  public DriveTrain() {

    leftSideFront = new WPI_VictorSPX(Constants.LEFT_SIDE_FRONT);
    leftSideFront.setInverted(false);
    leftSideBack = new WPI_VictorSPX(Constants.LEFT_SIDE_BACK);
    leftSideBack.setInverted(false);

    rightSideFront = new WPI_VictorSPX(Constants.RIGHT_SIDE_FRONT);
    rightSideFront.setInverted(true);
    rightSideBack = new WPI_VictorSPX(Constants.RIGSHT_SIDE_BACK);
    rightSideBack.setInverted(true);

    leftSideBack.follow(leftSideFront);
    rightSideBack.follow(rightSideFront);


    drive = new DifferentialDrive(leftSideFront, rightSideFront);

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run

  }

  public void driveWithJoysticks(XboxController controller, double speed) {

    drive.arcadeDrive(controller.getRawAxis(Constants.XBOX_LEFT_Y_AXIS) * speed,
        controller.getRawAxis(Constants.XBOX_LEFT_X_AXIS) * speed);

        
  }

  public void driveForward(double speed) {

    drive.tankDrive(speed, speed, false);

  }

  public void stop() {

    drive.stopMotor();
  }

}
