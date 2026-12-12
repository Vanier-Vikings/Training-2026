package frc.robot.Subsystems.ShooterSubsystem;

public class ShooterConstants {
    public static final int feederMotor = 1;
    public static final int followerMotor = 2;

    public static final double kFeederP = 0.0;
    public static final double kFeederI = 0.0;
    public static final double kFeederD = 0.0;
    
     public static final int time=5;
     public static final double gravity=-9.8;
     public static final int YDirection =2;
     public static final int Xdirection=1;
     public static final double heightOfRobot= 0.635;
     public static final double initialVelocity= 2*((double)YDirection-heightOfRobot)/time-gravity*time;
    




}
