package modules;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

// IMU Imports
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class DaDrivebaseModule {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor motorFL = null;
    private DcMotor motorFR = null;
    private DcMotor motorBL = null;
    private DcMotor motorBR = null;
    double drive_Input;
    double strafe_Input;
    double driveTurn;

    // Pinpoint
    GoBildaPinpointDriver pinpoint;

    private double yaw;

    // ---------------------------------------------- //

    public DaDrivebaseModule(DcMotor motorFL, DcMotor motorFR, DcMotor motorBL, DcMotor motorBR,  GoBildaPinpointDriver pinpoint)
    {
        this.pinpoint = pinpoint;

        this.motorFL = motorFL;
        this.motorFR = motorFR;
        this.motorBL = motorBL;
        this.motorBR = motorBR;
    }

    public void update_driveBase(double drive_Input, double strafe_Input, double driveTurn)
    {
        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();

        yaw = -pose2D.getHeading(AngleUnit.RADIANS);

        double theta = Math.atan2(drive_Input, strafe_Input);
        double r = Math.hypot(strafe_Input, drive_Input);

        theta = AngleUnit.normalizeRadians(theta - yaw);

        double drive_Mod = r * Math.sin(theta);
        double strafe_Mod = r * Math.cos(theta);

       // Denominator should be largest motor power, keeps robot from deactivating.
        double denominator = Math.max(Math.abs(strafe_Mod) + Math.abs(drive_Mod) + Math.abs(driveTurn), 1);
        //Translate inputs to outputs for motors
        double motorBL = (drive_Mod + driveTurn - strafe_Mod) / denominator;
        double motorBR = (drive_Mod - driveTurn - strafe_Mod) / denominator;
        double motorFL = (drive_Mod + driveTurn + strafe_Mod) / denominator;
        double motorFR = (drive_Mod - driveTurn + strafe_Mod) / denominator;

        this.motorBL.setPower (motorBL);
        this.motorBR.setPower (motorBR);
        this.motorFL.setPower (motorFL);
        this.motorFR.setPower (motorFR);
    }
}
