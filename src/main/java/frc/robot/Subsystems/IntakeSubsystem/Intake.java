package frc.robot.Subsystems.IntakeSubsystem;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.swerve.utility.WheelForceCalculator.Feedforwards;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.FeedForwardConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.SparkClosedLoopController;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Subsystems.IntakeSubsystem.IntakeConstants;
import frc.robot.Subsystems.ShooterSubsystem.ShooterConstants;
import yams.motorcontrollers.SmartMotorController.ClosedLoopControllerSlot;
import frc.robot.Subsystems.IntakeSubsystem.IntakeConstants;

public class Intake extends SubsystemBase {
    
 private final SparkMax pivotMotor;
 private final TalonFX rollerMotor;
 private final TalonFXConfiguration rollerConfig;
 private final SparkClosedLoopController mloop;
 

    public Intake(){

        pivotMotor = new SparkMax(IntakeConstants.pivotMotorID, MotorType.kBrushless);
        rollerMotor = new TalonFX(IntakeConstants.rollerMotorID);
        mloop = pivotMotor.getClosedLoopController();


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
            rollerConfig.Slot0.kD = IntakeConstants.rollerkD;
            rollerConfig.Slot0.kS = IntakeConstants.rollerkS;
   
            rollerMotor.getConfigurator().apply(rollerConfig);
    }  

    //Run the pivot motor by istelf to the desired anle
    public void runRoller()
    {
        final VelocityVoltage m_request = new VelocityVoltage(null).withSlot(0);
        rollerMotor.setControl(m_request.withVelocity(IntakeConstants.rollerRPM));
    }

    public void runpivot()
    {
        mloop.setSetpoint(IntakeConstants.deployedAngle, ControlType.kVelocity);
        
    }

    public void stopRoller(){
        final VelocityVoltage m_request = new VelocityVoltage(null).withSlot(0);
        rollerMotor.setControl(m_request.withVelocity(0));
    }

    public void retractIntake(){
        mloop.setSetpoint(IntakeConstants.homeAngle, ControlType.kVelocity);
        stopRoller();
    }

    public void reverseRoller(){
        final VelocityVoltage m_request = new VelocityVoltage(null).withSlot(0);
        rollerMotor.setControl(m_request.withVelocity(IntakeConstants.rollerOutake));
    }

       public void runIntake(){
        runRoller();
        runpivot();
    }

    public void runOutake() {
        reverseRoller();
        runpivot();
    }

    public Command intakeCommand(){
        return this.startEnd(() -> runIntake(), () -> retractIntake());
    }

    public Command reverseIntakeCommand(){
        return this.startEnd(() -> runOutake(), () -> retractIntake());
    }



    
}
