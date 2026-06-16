package first.robot.Mechanism.Interfaces;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.math.geometry.Pose2d;

public abstract class DriveIO extends Mechanism{

    public abstract Pose2d getPosition();
    public abstract Command DefaultCommand(CommandGamepad driverController);
    public abstract Command DriveDistance(double distance, double speed);
    public abstract Command SetMaxSpeed(double maxSpeed);
}