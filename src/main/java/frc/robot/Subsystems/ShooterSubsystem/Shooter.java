package frc.robot.Subsystems.ShooterSubsystem;

import frc.robot.Subsystems.ShooterSubsystem.ShooterConstants;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter {

    private final SparkMax feederMotor;

     public Shooter() {

     }
     
     public Command ShooterCommand() {
        return Commands.startEnd(() -> runShooter(), () -> stopShooter());
     }
}
