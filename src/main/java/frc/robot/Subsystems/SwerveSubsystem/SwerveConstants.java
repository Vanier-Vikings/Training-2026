package frc.robot.Subsystems.SwerveSubsystem;

import static org.wpilib.units.Units.RadiansPerSecond;
import static org.wpilib.units.Units.RotationsPerSecond;

import com.pathplanner.lib.config.PIDConstants;

import org.wpilib.math.controller.PIDController;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Rotation3d;
import org.wpilib.math.geometry.Transform3d;
import org.wpilib.math.util.Units;

public final class SwerveConstants {
    public static final double kPModuleTurningController = 0.5; // Controls how aggressively the module turns toward its target angle.
    public static final double kPModuleDriveController = 0; // Starts at zero; increase later when tuning drive responsiveness.
    public static final double kMaxSpeedMetersPerSecond = 10.0;

    public static final PIDController translationController = new PIDController(4, 0, 0);
    public static final PIDController rotationController = new PIDController(1, 0, 0);

    public static final int driveMotorCurrentLimit = 70;
    public static final int teleopDriveCurrentLimit = 70;
}