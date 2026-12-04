package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.opencv.core.Mat;

@Autonomous(name="Auto_2026_2027", group="Robot")
public class Auto_2026_2027 extends OpMode {

    //---Declare OpMode members.---//
    private DcMotor motorFR = null;
    private DcMotor motorFL = null;
    private DcMotor motorBR = null;
    private DcMotor motorBL = null;
    private DcMotor flywheel;
    private DcMotor transfer;
    private DcMotor intake;
    // IMU Stuff

    private double yaw;
    private ElapsedTime runtime = new ElapsedTime();

    double robotPinpointXError_prev = 0;
    double robotPinpointYError_prev = 0;
    double robotYawError_prev = 0;

    GoBildaPinpointDriver pinpoint;

    @Override
    public void init()
    {
        // Get a reference to the sensor
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        motorFR = hardwareMap.get(DcMotor.class, "motorFR");
        motorFL = hardwareMap.get(DcMotor.class, "motorFL");
        motorBR = hardwareMap.get(DcMotor.class, "motorBR");
        motorBL = hardwareMap.get(DcMotor.class, "motorBL");
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        // Configure the sensor
        configurePinpoint();

        // Set the location of the robot - this should be the place you are starting the robot from
        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));

        motorFR.setDirection(DcMotor.Direction.FORWARD);
        motorFL.setDirection(DcMotor.Direction.REVERSE);
        motorBL.setDirection(DcMotor.Direction.REVERSE);
        motorBR.setDirection(DcMotor.Direction.FORWARD);
    }

    @Override
    public void loop()
    {
        final PID PIDx = new PID(0.5, 0, 0.2);
        final PID PIDy = new PID(0.5, 0, 0.2);
        final PID PIDyaw = new PID(0.5, 0, 0.2);

        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();

        yaw = - pose2D.getHeading(AngleUnit.DEGREES);

// where robot going
        // position 1
        double robotXDestination = 0;
        double robotYDestination = 0;
        double robotYawDesired = 90;

        // position 2
//        double robotXDestination = 10;
//        double robotYDestination = 0;
//        double robotYawDesired = 90;

        // Trying to get time
        long time_current = System.nanoTime();
        long endTime = System.nanoTime();

        double robotXPosition = pose2D.getX(DistanceUnit.INCH);
        double robotYPosition = pose2D.getY(DistanceUnit.INCH);

        // Get error
        double robotPinpointXError_current = robotXDestination - robotXPosition;
        double robotPinpointYError_current = robotYDestination - robotYPosition;
        double robotYawError_current = robotYawDesired - pose2D.getHeading(AngleUnit.DEGREES);

        double robotXDerivative = ((robotPinpointXError_current - robotPinpointXError_prev) / (time_current - endTime));
        double robotYDerivative = ((robotPinpointYError_current - robotPinpointYError_prev) / (time_current - endTime));
        double robotYawDerivative = ((robotYawError_current - robotYawError_prev) / (time_current - endTime));

        double robotTotalError = Math.abs(robotPinpointXError_current) + Math.abs(robotPinpointYError_current) + Math.abs(robotYawError_current);

        double drive_Input = robotPinpointXError_current / robotTotalError;
        double strafe_Input = robotPinpointYError_current / robotTotalError;
        double turn_Input = (robotYawError_current / robotTotalError)/4;

        //Auto Druve vase!
//        auto_drivebase(robotPinpointXError, robotPinpointYError, robotYawError);
        auto_drivebase(drive_Input, strafe_Input, turn_Input);

        PIDx.calculate(robotPinpointXError_current, robotPinpointXError_prev, time_current);
        PIDy.calculate(robotPinpointYError_current, robotPinpointYError_prev, time_current);
        PIDyaw.calculate(robotYawError_current, robotYawError_prev, time_current);
//        if (robotYawError > 10)
//        {
//            auto_drivebase(0, 0, turn_Input);
//        }

//        robotPinpointXError_prev = robotPinpointXError_current;
//        robotPinpointYError_prev = robotPinpointYError_current;
//        robotYawError_prev = robotYawError_current;
//

        telemetry.addData("X coordinate (IN)", pose2D.getX(DistanceUnit.INCH));
        telemetry.addData("Y coordinate (IN)", pose2D.getY(DistanceUnit.INCH));
        telemetry.addData("Heading angle (DEGREES)", pose2D.getHeading(AngleUnit.DEGREES));
    }

    public void configurePinpoint(){

        pinpoint.setOffsets(-84.0, -168.0, DistanceUnit.MM); //these are tuned for 3110-0002-0001 Product Insight #1

        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD,
                GoBildaPinpointDriver.EncoderDirection.FORWARD);

        pinpoint.resetPosAndIMU();
    }

    public void auto_drivebase(double drive_Input, double strafe_Input, double driveTurn){

        double theta = Math.atan2(drive_Input, strafe_Input);
        double r = Math.hypot(strafe_Input, drive_Input);

        theta = AngleUnit.normalizeRadians(theta - yaw);

        double drive_Mod = r * Math.sin(theta);
        double strafe_Mod = r * Math.cos(theta);

        //Translate inputs to outputs for motors
        motorBL.setPower (drive_Mod + driveTurn - strafe_Mod);
        motorBR.setPower (drive_Mod - driveTurn - strafe_Mod);
        motorFL.setPower (drive_Mod + driveTurn + strafe_Mod);
        motorFR.setPower (drive_Mod - driveTurn + strafe_Mod);

        // Telemetry
        telemetry.addData("X Error", drive_Input);
        telemetry.addData("Y Error", strafe_Input);

        }

    private static class PID{
        double kP;
        double kI;
        double kD;

        PID(double kP, double kI, double kD)
        {
            this.kP = kP;
            this.kI = kI;
            this.kD = kD;
        }
        double calculate (double error, double error_prev, double delta_time)
        {
            double derivative = (error - error_prev) / delta_time;
            return (kP * error) + (kD * derivative);
        }
    }
    }
