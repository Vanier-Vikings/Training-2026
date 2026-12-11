package frc.robot.Subsystems.SpindexerSubsystem;

import frc.robot.Subsystems.SpindexerSubsystem.SpindexerConstants;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Spindexer extends SubsystemBase {
    
    public Spindexer() {   
    }  

    public Command spindexerCommand () {
        return this.startEnd(() -> runSpindexer(SpindexerConstants.m_voltage), () -> stopSpindexer());
        
    } 
    
}
