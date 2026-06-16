// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.commands;

import org.wpilib.command3.Command;
import first.robot.Constants.AutoConstants;
import first.robot.Mechanism.Interfaces.DriveIO;
import first.robot.Mechanism.Interfaces.HatchIO;

/** Container for auto command factories. */
public final class Autos {
  /** A simple auto routine that drives forward a specified distance, and then stops. */
  public static Command simpleAuto(DriveIO drive) {
    return drive.DriveDistance(AutoConstants.kAutoDriveDistanceInches, AutoConstants.kAutoDriveSpeed);
  }

  /** A complex auto routine that drives forward, drops a hatch, and then drives backward. */
  public static Command complexAuto(DriveIO driveSubsystem, HatchIO hatchSubsystem) {
    // NOTE: requirement behavior.
    // To require each mechanism for while it's active, replace `requiring` with `noRequirements`.
    return Command.requiring(driveSubsystem, hatchSubsystem)
        .executing(
            coro -> {
              // Drive forward up to the front of the cargo ship
              coro.await(driveSubsystem.DriveDistance(
                AutoConstants.kAutoDriveDistanceInches, 
                AutoConstants.kAutoDriveSpeed));

              // Release the hatch
              coro.await(hatchSubsystem.releaseHatchCommand());

              // Drive backward the specified distance
              coro.await(driveSubsystem.DriveDistance(
                AutoConstants.kAutoDriveDistanceInches, 
                AutoConstants.kAutoDriveSpeed));
            })
        .named("Complex Auto");
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
