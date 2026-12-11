package frc.robot.Subsystems.IntakeSubsystem;

import org.wpilib.hardware.bus.CANPort;
import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.hardware.CANcoder;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import org.wpilib.command2.SubsystemBase;

public class Intake extends SubsystemBase {
    
    private final SparkMax pivotMotor;
    private final TalonFX rollerMotor;
    private final CANcoder pivotEncoder;

    public Intake()
    {
        pivotMotor = new SparkMax(CANPort.CAN_S0, IntakeConstants.pivotMotorID, MotorType.kBrushless);
        rollerMotor = new TalonFX(IntakeConstants.rollerMotorID, new CANBus(CANPort.CAN_S0));
        pivotEncoder = new CANcoder(IntakeConstants.CANcoderID, new CANBus(CANPort.CAN_S0));
        // SparkMaxConfig pivotConfig = new SparkMaxConfig();
        //     .smartCurrentlimit()
    }
}
