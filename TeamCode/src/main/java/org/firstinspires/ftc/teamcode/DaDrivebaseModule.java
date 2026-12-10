package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

// IMU Imports
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.opencv.core.Mat;

public class DaDrivebaseModule {

    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor motorFL = null;
    private DcMotor motorFR = null;
    private DcMotor motorBL = null;
    private DcMotor motorBR = null;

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

    public void update_driveBase(double drive_mod, double strafe_mod, double driveTurn)
    {


        //Get variables from the gamepad
        double drive_Input =
        double strafe_Input = gamepad1.left_stick_x;
        double driveTurn = gamepad1.right_stick_x;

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

    public void update_Drive(double x, double y, double turn)
    {
        double botHeading =  this.pinpoint.getHeading(AngleUnit.RADIANS);  //=0 ODO IMU


        // Rotate the movement direction counter to the bot's rotation
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

        rotX = rotX * 1.1;  // Counteract imperfect strafing

    }
}
