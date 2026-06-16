// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Command;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.driverstation.Gamepad;
import first.robot.Constants.OIConstants;
import first.robot.Mechanism.DriveMechanism;
import first.robot.Mechanism.HatchMechanism;
import first.robot.Mechanism.Interfaces.DriveIO;
import first.robot.Mechanism.Interfaces.HatchIO;
import first.robot.commands.Autos;

import org.wpilib.smartdashboard.SendableChooser;
import org.wpilib.smartdashboard.SmartDashboard;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems
  private final DriveIO robotDrive = new DriveMechanism();
  private final HatchIO hatchSubsystem = new HatchMechanism();

  // Retained command handles

  // The autonomous routines
  // A simple auto routine that drives forward a specified distance, and then stops.
  private final Command simpleAuto = Autos.simpleAuto(robotDrive);
  // A complex auto routine that drives forward, drops a hatch, and then drives backward.
  private final Command complexAuto = Autos.complexAuto(robotDrive, hatchSubsystem);

  // A chooser for autonomous commands
  SendableChooser<Command> chooser = new SendableChooser<>();

  // The driver's controller
  CommandGamepad driverController = new CommandGamepad(OIConstants.kDriverControllerPort);

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer() {
    // Configure the button bindings
    configureButtonBindings();

    // Configure default commands
    // Set the default drive command to split-stick arcade drive
    robotDrive.setDefaultCommand(
        // A split-stick arcade command, with forward/backward controlled by the left
        // hand, and turning controlled by the right.
        robotDrive.DefaultCommand(driverController));

    // Add commands to the autonomous command chooser
    chooser.setDefaultOption("Simple Auto", simpleAuto);
    chooser.addOption("Complex Auto", complexAuto);

    // Put the chooser on the dashboard
    SmartDashboard.putData("Autonomous", chooser);
  }

  /**
   * Use this method to define your button->command mappings. Buttons can be created by
   * instantiating a {@link org.wpilib.driverstation.GenericHID} or one of its subclasses ({@link
   * org.wpilib.driverstation.Joystick} or {@link Gamepad}), and then passing it to a {@link
   * org.wpilib.command3.button.JoystickButton}.
   */
  private void configureButtonBindings() {
    // Grab the hatch when the Circle button is pressed.
    driverController.eastFace().onTrue(hatchSubsystem.grabHatchCommand());
    // Release the hatch when the Square button is pressed.
    driverController.westFace().onTrue(hatchSubsystem.releaseHatchCommand());
    // While holding R1, drive at half speed
    driverController
        .rightBumper()
        .onTrue(robotDrive.SetMaxSpeed(.5))
        .onFalse(robotDrive.SetMaxSpeed(1));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    return chooser.getSelected();
  }
}
