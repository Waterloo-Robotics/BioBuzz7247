package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ColorSensor;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.teamcode.flywheelModule;


// IMU Imports
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AngularVelocity;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.opencv.core.Mat;


@TeleOp(name="teleop_26", group="Iterative OpMode")
public class teleop_26 extends OpMode
{
    // Declare OpMode members.
    private ElapsedTime runtime = new ElapsedTime();

    private DcMotor motorFL = null;
    private DcMotor motorFR = null;
    private DcMotor motorBL = null;
    private DcMotor motorBR = null;
    private ColorSensor colorSensor;
    private Servo RGB;

    // Robot components
    private flywheelModule flywheelControl;
    private DcMotor flywheel;
    private DcMotor transfer;
    private DcMotor intake;

    boolean intakeOn = false;
    boolean transferOn = false;
    boolean flywheelOn = false;
    boolean closePollen = false;
    boolean sensorAutomationEnabled = true;
    private double flywheelPower;
    private double flywheelRPM;


    // PP stuff
    GoBildaPinpointDriver pinpoint;

    private double yaw;

    @Override
    public void init() {

        flywheelPower = 0.438;
        telemetry.addData("Status", "Initialized");


        // Wheel Hardware Map
        motorFR = hardwareMap.get(DcMotor.class, "motorFR");
        motorFL = hardwareMap.get(DcMotor.class, "motorFL");
        motorBL = hardwareMap.get(DcMotor.class, "motorBL");
        motorBR = hardwareMap.get(DcMotor.class, "motorBR");

        // Robot Components Hardware Map
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        intake = hardwareMap.get(DcMotor.class, "intake");

        colorSensor = hardwareMap.get(ColorSensor.class, "colorSensor");
        RGB = hardwareMap.get(Servo.class, "RGB");
        RGB.setPosition(0.0);

        // Pinpoint IMU!
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        // Configure the PP
        configurePinpoint();

        motorFL.setDirection(DcMotor.Direction.REVERSE);
        motorBL.setDirection(DcMotor.Direction.REVERSE);
        motorFR.setDirection(DcMotor.Direction.FORWARD);
        motorBR.setDirection(DcMotor.Direction.FORWARD);

        // Modules
        flywheelControl = new flywheelModule(flywheel);
        flywheelRPM = 0;
        flywheel.setDirection(DcMotor.Direction.REVERSE);


        // Set the location of the robot - this should be the place you are starting the robot from
        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.RADIANS, 0));

        // Tell the driver that initialization is complete.
        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void start() {
        runtime.reset();
    }

    @Override
    public void loop() {
        pinpoint.update();
        Pose2D pose2D = pinpoint.getPosition();

        telemetry.addData("X coordinate (IN)", pose2D.getX(DistanceUnit.INCH));
        telemetry.addData("Y coordinate (IN)", pose2D.getY(DistanceUnit.INCH));
        telemetry.addData("Heading angle (DEGREES)", pose2D.getHeading(AngleUnit.RADIANS));

        yaw = -pose2D.getHeading(AngleUnit.RADIANS);

        int red = colorSensor.red();
        int green = colorSensor.green();
        int blue = colorSensor.blue();

        if (red >= 45 && green >= 65 && green > blue + 15 && red > blue) {
            closePollen = true;
            RGB.setPosition(0.388);
        } else {
            closePollen = false;
            RGB.setPosition(0.0);
        }

        telemetry.addData("Pollen Detected", closePollen);
        telemetry.addData("Sensor Automation", sensorAutomationEnabled);
        telemetry.addData("Color R/G/B", red + " / " + green + " / " + blue);

        // call upon robot components
        flywheel();
        intake();
        transfer();
        driveBase();

        if (motorFL.getPower() > 1 || motorFR.getPower() > 1 || motorBR.getPower() > 1 || motorBL.getPower() > 1) {
            motorFL.setPower(0.85);
        }

        if (gamepad1.touchpad) {
            intake.setPower(-1);
            flywheel.setPower(-1);
        }
        // Begin Controls
        // Transfer activate
        if (gamepad1.right_bumper  || gamepad2.right_bumper)
        {
            transferOn = true;
        } else {
            transferOn= false;
        }

        if (gamepad1.left_bumper  || gamepad2.left_bumper )
        {
            intakeOn = !intakeOn;
        } else {
            intakeOn = false;
        }

        // Flywheel Stuff
        if (gamepad1.right_trigger >0.5  || gamepad2.right_trigger > 0.5) {
            flywheelRPM = 2153;
        }
        if (gamepad1.left_trigger >0.5  || gamepad2.left_trigger > 0.5) {
            flywheelRPM = 0;
        }


//        flywheelRPM += gamepad1.right_trigger * 25;
//        flywheelRPM -= gamepad1.left_trigger * 25;

        flywheelRPM = Math.max(0, Math.min(4200, flywheelRPM));
        flywheelControl.set_speed((int) flywheelRPM);
        // Flywheel Power
        flywheelControl.set_speed((int) flywheelRPM);

//        if (gamepad1.dpadDownWasPressed()) {
//            flywheelPower = .60;
//            sensorAutomationEnabled = false;
//        }
//        if (gamepad1.dpadUpWasPressed()) {
//            flywheelPower = 0.55;
//        }
        if(gamepad1.options) {
            // You could use readings from April Tags here to give a new known position to the pinpoint
            pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.RADIANS, 0));
        }
        // Telemetry for Controls
        telemetry.addData("Flywheel RPM", flywheelRPM);
        telemetry.addData("PID Error", flywheelControl.pid_controller.error);
        telemetry.addData("Motor Speed", flywheelControl.motor_speed_rpm);
        telemetry.addData("Feedforward", flywheelControl.feedforward_power);
        telemetry.addData("PID Power", flywheelControl.pid_power);
        telemetry.update();

    }

    public void driveBase()
    {
        //Get variables from the gamepad
        double drive_Input = gamepad1.left_stick_y;
        double strafe_Input = gamepad1.left_stick_x;
        double driveTurn = gamepad1.right_stick_x;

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
    }

    // Begin Controls
    public void flywheel()
    {
        // flywheelOn = gamepad1.right_bumper;

        // Flywheel on
//        if(flywheelOn){
//            flywheelRPM = 2153;
//        }
//        else{
//            flywheelRPM = 0 ;
//        }

        // Intake activate
    }

    public void intake() //Intake Function
    {
        intakeOn = gamepad1.left_bumper;
        if(intakeOn){
            intake.setPower(1);
        }
        else {
            intake.setPower(0);
        }
    }
    public void transfer()
    {
        if(transferOn && (!sensorAutomationEnabled || !closePollen || flywheel.getPower() > 0.1)) {
            transfer.setPower(1);
        } else {
            transfer.setPower(0);
        }
    }

    // End controls
    public void configurePinpoint(){

        pinpoint.setOffsets(-84.0, -168.0, DistanceUnit.MM); //these are tuned for 3110-0002-0001 Product Insight #1
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        // X and Y positions
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD,
                //X Top, Y Bottom
                GoBildaPinpointDriver.EncoderDirection.FORWARD);

        pinpoint.resetPosAndIMU();
    }

}