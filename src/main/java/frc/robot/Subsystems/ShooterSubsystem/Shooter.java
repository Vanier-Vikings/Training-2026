package frc.robot.Subsystems.ShooterSubsystem;

import frc.robot.Subsystems.ShooterSubsystem.ShooterConstants;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter {

   private final TalonFX feederMotor;
   private final TalonFX followerMotor;
    private final TalonFXConfiguration feederMotorConfig;
    private final TalonFXConfiguration followerMotorConfig;
   

     public Shooter() {
     
      feederMotor = new TalonFX(ShooterConstants.feederMotor);
      followerMotor = new TalonFX(ShooterConstants.followerMotor);
      feederMotorConfig = new TalonFXConfiguration();
      followerMotorConfig = new TalonFXConfiguration();
      feederMotorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
      feederMotorConfig.CurrentLimits.StatorCurrentLimit = 100; // put in constants 
      feederMotorConfig.CurrentLimits.SupplyCurrentLimit = 40;//put in constants
      feederMotorConfig.Slot0.kD = 0.0;
      feederMotorConfig.Slot0.kI = 0.0;
      feederMotorConfig.Slot0.kP = 0.1;
      flywheelConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
       feederMotorConfig.MotorOutput.Inverted = InvertedValue.Clockwise_Positive;

        shooterLeaderMotor.getConfigurator().apply(flywheelConfig);
        shooterFollowerMotor.setControl(new Follower(ShooterConstants.shooterLeaderMotor, MotorAlignmentValue.Opposed));




     }

     
     public Command ShooterCommand() {
        return Commands.startEnd(() -> runMotor(), () -> stopShooter());
     }

     private void runMotor(int speed){
      feederMotor.speed(1);  

     }
     private void stopShooter(int speed){
      feederMotor.speed(0);  
     }
}
