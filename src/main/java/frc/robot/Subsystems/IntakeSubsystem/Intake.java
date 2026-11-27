package frc.robot.Subsystems.IntakeSubsystem;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.swerve.utility.WheelForceCalculator.Feedforwards;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.FeedbackSensor;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.IntakeSubsystem.IntakeConstants;
import yams.motorcontrollers.SmartMotorController.ClosedLoopControllerSlot;
import frc.robot.Subsystems.IntakeSubsystem.IntakeConstants;

public class Intake extends SubsystemBase {
    
 private final SparkMax pivotMotor;
 private final TalonFX rollerMotor;
 private final TalonFXConfiguration rollerConfig;
 

    public Intake(){

        pivotMotor = new SparkMax(IntakeConstants.pivotMotorID, MotorType.kBrushless);
        rollerMotor = new TalonFX(IntakeConstants.pivotMotorID);


        SparkMaxConfig pivotConfig = new SparkMaxConfig();

            pivotConfig
            .smartCurrentLimit(40)
            .idleMode(IdleMode.kBrake)
            .inverted(false);   

            pivotConfig.closedLoop
                 .feedbackSensor(FeedbackSensor.kAbsoluteEncoder)
                .p(IntakeConstants.pivotkP)
                .i(IntakeConstants.pivotkI)
                .d(IntakeConstants.pivotkD)
                .outputRange(-1,1);

            

            pivotMotor.configure(pivotConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters); 

            pivotConfig.closedLoop.maxMotion
            .cruiseVelocity(1000)
            .maxAcceleration(1000)
            .allowedProfileError(1);

            rollerConfig = new TalonFXConfiguration();
            rollerConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;

            rollerConfig.CurrentLimits.StatorCurrentLimit = 40;
            rollerConfig.Slot0.kP = IntakeConstants.rollerkP;
            rollerConfig.Slot0.kI = IntakeConstants.rollerkI;
            rollerConfig.Slot0.kD = IntakeConstants.rollerKd;

            rollerMotor.getConfigurator().apply(rollerConfig);
    }  


    
}
