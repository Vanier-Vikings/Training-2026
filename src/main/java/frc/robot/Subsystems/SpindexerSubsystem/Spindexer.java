package frc.robot.Subsystems.SpindexerSubsystem;

import org.wpilib.hardware.bus.CANPort;
import org.wpilib.telemetry.Telemetry;
import org.wpilib.command2.Command;
import org.wpilib.command2.Commands;
import org.wpilib.command2.SubsystemBase;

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
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkBaseConfig;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.util.StatusLogger;

public class Spindexer extends SubsystemBase 
{
    private final SparkMax spinMotor;
    private final SparkMaxConfig spinMotorConfig;
    private double m_voltage = SpindexerConstants.m_voltage;

    public Spindexer() 
    {
        spinMotor = new SparkMax(CANPort.CAN_S0, SpindexerConstants.spindexerMotorID, SparkLowLevel.MotorType.kBrushless);
        spinMotorConfig = new SparkMaxConfig();

            spinMotorConfig
                .smartCurrentLimit(40)
                .idleMode(IdleMode.kBrake)
                .inverted(false);
            
        spinMotor.configure(spinMotorConfig, ResetMode.kNoResetSafeParameters, PersistMode.kNoPersistParameters);   
        
            Telemetry.log("Target Position", 0);
            Telemetry.log("Target Voltage", m_voltage);
            Telemetry.log("Control Mode", false);         
    }  

    public void runSpindexer(double voltage) {
        spinMotor.setVoltage(voltage);
    }

    public void stopSpindexer() {
        spinMotor.setVoltage(0.0);
    }

    public Command spindexerCommand () {
        return this.startEnd(() -> runSpindexer(m_voltage), () -> stopSpindexer());
    }    
}
