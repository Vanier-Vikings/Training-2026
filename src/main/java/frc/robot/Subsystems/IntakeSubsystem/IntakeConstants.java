package frc.robot.Subsystems.IntakeSubsystem;

public class IntakeConstants {
    public static final int pivotMotorID = 14;
    public static final int rollerMotorID = 15;
    public static final int CANcoderID = 16;

    public static final double pivotkP = 0.1;
    public static final double pivotkI = 0.0;
    public static final double pivotkD = 0.001; 

    public static final double rollerkP = 0.1;
    public static final double rollerkI = 0.0;
    public static final double rollerkD = 0.0;
    public static final double rollerkS = 0.0;


    public static final double CANcoderOffset = 0.4951; 

    public static final double rollerRPM = 2500.0;
    public static final double rollerSlow = 300.0;
    public static final double rollerOutake = -1000.0;

    public static final double homeAngle = 20; // this angle is not set in stone still need to be tuned
    public static final double deployedAngle = 180; // this angle is not set in stone still need to be tuned
    public static final double startingPosAngle = 20; // this angle is not set in stone still needs to be tuned 
    
}
