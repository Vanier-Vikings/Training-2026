package frc.robot.Subsystems.ShooterSubsystem;

import frc.robot.Subsystems.ShooterSubsystem.ShooterConstants;
import org.wpilib.units.measure.Velocity;
import org.wpilib.framework.TimedRobot;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.StartEndCommand;
import org.wpilib.command2.SubsystemBase;

import java.util.ResourceBundle.Control;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.StatusCode;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.configs.CurrentLimitsConfigs;
import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.spark.SparkAbsoluteEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.thrifty.core.MotorConfig;
import com.revrobotics.config.BaseConfig;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.FeedbackSensor;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.AbsoluteEncoder;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.util.StatusLogger;

public class Shooter extends SubsystemBase{

    private final SparkMax feederMotor;
    private SparkMaxConfig feederConfig; 
    private final AbsoluteEncoder feederEncoder; // Used to run feeder with velocity control
    public final VelocityVoltage m_request = new VelocityVoltage(null);

    private final TalonFX hoodMotor;
    private final TalonFXConfiguration hoodConfig;

    public Shooter() {
        
        hoodMotor = new TalonFX(ShooterConstants.hoodMotorID, new CANBus(CANPort.CAN_S0));
        feederMotor = new SparkMax(CANPort.CAN_S0, ShooterConstants.feederMotorID, MotorType.kBrushless);
        
            feederEncoder = feederMotor.getAbsoluteEncoder();
            feederConfig = new SparkMaxConfig(); 

                // feederConfig.encoder
                //     .velocityConversionFactor(1); // Probably accidental removal. See here: https://www.chiefdelphi.com/t/2027-revlib-alpha-removes-position-and-velocity-conversion-factors/524949

                feederConfig.closedLoop 
                //velocity control
                    .feedbackSensor(FeedbackSensor.kAbsoluteEncoder)
                    .pid(ShooterConstants.kFeederP, ShooterConstants.kFeederI, ShooterConstants.kFeederD);
                    
                feederConfig
                    .smartCurrentLimit(ShooterConstants.feederCurrentStallLimit)
                    .inverted(false)
                    .idleMode(IdleMode.kBrake);
  
            feederMotor.configure(feederConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);
            
                Telemetry.log("Shooter RPS", ShooterConstants.targetRPS);
                Telemetry.log("Target V", ShooterConstants.targetV);
                Telemetry.log("Control Mode", false);
                Telemetry.log("Reset Encoder", false);

        hoodConfig = new TalonFXConfiguration()
            .withSlot0(
                new Slot0Configs()
                    .withKP(ShooterConstants.kHoodP)
                    .withKI(ShooterConstants.kHoodI)
                    .withKD(ShooterConstants.kHoodD)
                    .withKS(ShooterConstants.kHoodS)
                    .withKV(ShooterConstants.kHoodV)
                    .withKA(ShooterConstants.kHoodA)
                    .withKG(ShooterConstants.kHoodG)
            );
        hoodConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        hoodConfig.MotionMagic.MotionMagicCruiseVelocity = ShooterConstants.hoodMotorCruiseVelocity;
        hoodConfig.MotionMagic.MotionMagicAcceleration = ShooterConstants.hoodMotorAcceleration;

        hoodMotor.getConfigurator().apply(hoodConfig);
        hoodMotor.setPosition(0);
    }

    public void stopShooter() {
        feederMotor.setVoltage(0);
        hoodMotor.setControl(m_request.withVelocity(0));
    }

    public void runShooter() {
        feederMotor.setVoltage(ShooterConstants.targetV);
        hoodMotor.setControl(m_request.withVelocity(ShooterConstants.targetRPS));
    }

    public Command ShooterCommand() {
        return Commands.startEnd(() -> runShooter(), () -> stopShooter());
    }

    @Override
    public void periodic(){
        Telemetry.log("Shooter RPS", feederEncoder.getVelocity());
    }

    @Override
    public void simulationPeriodic(){}
}
