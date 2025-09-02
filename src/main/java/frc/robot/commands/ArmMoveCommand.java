package frc.robot.commands;

import frc.robot.subsystems.Arm;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.function.Supplier;

public class ArmMoveCommand extends Command {
  private final Arm m_arm;
  private final Supplier<Double> m_yaxisSpeedSupplier;

  /**
   * Creates a new ArcadeDrive. This command will drive your robot according to the speed supplier
   * lambdas. This command does not terminate.
   *
   * @param drivetrain The drivetrain subsystem on which this command will run
   * @param xaxisSpeedSupplier Lambda supplier of forward/backward speed
   * @param zaxisRotateSupplier Lambda supplier of rotational speed
   */
  public ArmMoveCommand(
      Arm arm,
      Supplier<Double> yaxisSpeedSupplier)
      {
    m_arm = arm;
    m_yaxisSpeedSupplier = yaxisSpeedSupplier;
    addRequirements(arm);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {}

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double move = -m_yaxisSpeedSupplier.get();
    m_arm.moveArm(move);
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {}

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return false;
  }
}
