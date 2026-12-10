
package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

// IMU Imports
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

import modules.DaDrivebaseModule;
import modules.PinpointModule;


@TeleOp(name="teleop_26", group="Iterative OpMode")
public class teleop_26 extends OpMode
{
    // -------------- //
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor motorFL = null;
    private DcMotor motorFR = null;
    private DcMotor motorBL = null;
    private DcMotor motorBR = null;
    DaDrivebaseModule drivebase;

    // -------------- //
    private DcMotor flywheel;
    private DcMotor transfer;
    private DcMotor intake;

    boolean intakeOn = false;
    boolean transferOn = false;
    boolean flywheelOn = false;
    private double flywheelPower;

    // -------------- //
    GoBildaPinpointDriver pinpoint;

    @Override
    public void init() {
        motorFR = hardwareMap.get(DcMotor.class, "motorFR");
        motorFL = hardwareMap.get(DcMotor.class, "motorFL");
        motorBL = hardwareMap.get(DcMotor.class, "motorBL");
        motorBR = hardwareMap.get(DcMotor.class, "motorBR");
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        motorFL.setDirection(DcMotor.Direction.REVERSE);
        motorBL.setDirection(DcMotor.Direction.REVERSE);
        motorFR.setDirection(DcMotor.Direction.FORWARD);
        motorBR.setDirection(DcMotor.Direction.FORWARD);
        drivebase = new DaDrivebaseModule(motorFL, motorBL, motorBR, motorFR, pinpoint);

        // -------------- //
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        intake = hardwareMap.get(DcMotor.class, "intake");
        flywheel.setDirection(DcMotor.Direction.REVERSE);
        flywheelPower = 0.535;

        // -------------- //
        configurePinpoint();
        // Set the location of the robot - this should be the place you are starting the robot from
        pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.RADIANS, 0));


        telemetry.addData("Status", "Initialized");
    }

    @Override
    public void start() {
        runtime.reset();
    }

    @Override
    public void loop() {
        pinpoint.update();
        drivebase.update_driveBase(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        Pose2D pose2D = pinpoint.getPosition();

        // -------------- //
        double drive_Input = gamepad1.left_stick_y;
        double strafe_Input = gamepad1.left_stick_x;
        double driveTurn = gamepad1.right_stick_x;

        // -------------- //
        flywheel();
        intake();
        transfer();
        new DaDrivebaseModule(motorBL, motorBR, motorFR, motorFL, pinpoint);

        //------------Intake, Transfer, Flywheel------------//
        if (motorFL.getPower() > 1 || motorFR.getPower() > 1 || motorBR.getPower() > 1 || motorBL.getPower() > 1) {
            motorFL.setPower(0.85);
        }

        if (gamepad1.touchpad) {
            intake.setPower(-1);
            flywheel.setPower(-1);
        }

        if (gamepad1.left_trigger > 0.5 || gamepad2.left_trigger > 0.5)
        {
            transferOn = true;
        } else {
            transferOn= false;
        }

        if (gamepad1.right_trigger > 0.5 || gamepad2.left_trigger > 0.5)
        {
            intakeOn = !intakeOn;
        } else {
            intakeOn = false;
        }

        if (gamepad1.rightBumperWasReleased() || gamepad2.rightBumperWasReleased()) {
            flywheelOn = !flywheelOn;
        }

//        if (gamepad1.dpadDownWasPressed()) {
//            flywheelPower = .60;
//        }
//
//        if (gamepad1.dpadUpWasPressed()) {
//            flywheelPower = 0.55;
//        }

        if(gamepad1.options) {
            // You could use readings from April Tags here to give a new known position to the pinpoint
            pinpoint.setPosition(new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.RADIANS, 0));

        // -------------- //
            telemetry.addData("X coordinate (IN)", pose2D.getX(DistanceUnit.INCH));
            telemetry.addData("Y coordinate (IN)", pose2D.getY(DistanceUnit.INCH));
            telemetry.addData("Heading angle (DEGREES)", pose2D.getHeading(AngleUnit.RADIANS));
        }
    }

    // Begin Controls
    public void flywheel()
    {
      // flywheelOn = gamepad1.right_bumper;

        // Flywheel on
        if(flywheelOn){
            flywheel.setPower(flywheelPower);
        }
        else{
            flywheel.setPower(0);
        }

        // Intake activate
    }

    public void intake() //Intake Function
    {
//        intakeOn = gamepad1.left_bumper;
        if(intakeOn){
            intake.setPower(1);
        }
        else {
            intake.setPower(0);
        }
    }
    public void transfer()
    {
        if(transferOn) {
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
