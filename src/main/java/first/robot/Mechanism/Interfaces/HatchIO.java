package first.robot.Mechanism.Interfaces;

import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

public abstract class HatchIO extends Mechanism{
    public abstract Command grabHatchCommand();
    public abstract Command releaseHatchCommand();
}
