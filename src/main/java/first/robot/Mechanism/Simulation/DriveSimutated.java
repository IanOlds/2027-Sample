package first.robot.Mechanism.Simulation;

import org.wpilib.command3.Command;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.math.geometry.Pose2d;

import first.robot.Mechanism.Interfaces.DriveIO;

public class DriveSimutated extends DriveIO{

    @Override
    public Pose2d getPosition() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getPosition'");
    }

    @Override
    public Command DefaultCommand(CommandGamepad driverController) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'DefaultCommand'");
    }

    @Override
    public Command DriveDistance(double distance, double speed) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'DriveDistance'");
    }

    @Override
    public Command SetMaxSpeed(double maxSpeed) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'SetMaxSpeed'");
    }

}
