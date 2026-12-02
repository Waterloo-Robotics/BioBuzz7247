package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
@Autonomous(name="CybotsAuto", group="Robot")
@Disabled
public class CybotsAuto extends LinearOpMode {

    private DcMotor motorFR = null;
    private DcMotor motorFL = null;
    private DcMotor motorBR = null;
    private DcMotor motorBL = null;
    private DcMotor flywheel;
    private DcMotor transfer;
    private DcMotor intake;
    private double motorPower = -0.6;

    private ElapsedTime runtime = new ElapsedTime();

    @Override
    public void runOpMode() {

        motorFR = hardwareMap.get(DcMotor.class, "motorFR");
        motorFL = hardwareMap.get(DcMotor.class, "motorFL");
        motorBR = hardwareMap.get(DcMotor.class, "motorBR");
        motorBL = hardwareMap.get(DcMotor.class, "motorBL");


        motorFR.setDirection(DcMotor.Direction.FORWARD);
        motorFL.setDirection(DcMotor.Direction.REVERSE);
        motorBL.setDirection(DcMotor.Direction.REVERSE);
        motorBR.setDirection(DcMotor.Direction.FORWARD);

        // Robot Components Hardware Map
        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
        transfer = hardwareMap.get(DcMotor.class, "transfer");
        intake = hardwareMap.get(DcMotor.class, "intake");

        waitForStart();


        if (opModeIsActive()) {
            sleep(10000);
            // speed up flywheel
            flywheel.setPower(-0.5);
            sleep(3000);

            // transfer
            intake.setPower(1);
            transfer.setPower(1);
            sleep(1000);

            intake.setPower(0);
            transfer.setPower(0);
            sleep(1000);

            intake.setPower(1);
            transfer.setPower(1);
            sleep(1000);

            intake.setPower(0);
            transfer.setPower(0);
            sleep(1000);

            intake.setPower(1);
            transfer.setPower(1);
            sleep(2000);

            // turn off after launching
            flywheel.setPower(0.0);
            intake.setPower(0);
            transfer.setPower(0);
            sleep(1000);

            // -=-=-==--=-==--=-=-=-==-=-

            // forward
            motorFL.setPower(motorPower);
            motorFR.setPower(motorPower);
            motorBL.setPower(motorPower);
            motorBR.setPower(motorPower);
            sleep(200);

            // stop
            motorFL.setPower(0);
            motorFR.setPower(0);
            motorBL.setPower(0);
            motorBR.setPower(0);
            sleep(500);

            // go right
            motorBL.setPower(motorPower);
            motorFL.setPower(motorPower);
            sleep(800);

            motorBR.setPower(0);
            motorFR.setPower(0);
            sleep(200);

            // forward slightly

            motorFL.setPower(-motorPower);
            motorFR.setPower(-motorPower);
            motorBL.setPower(-motorPower);
            motorBR.setPower(-motorPower);
            sleep(1000);

            motorFL.setPower(0);
            motorFR.setPower(0);
            motorBL.setPower(0);
            motorBR.setPower(0);

          /*  sleep(500);

            motorFL.setPower(1);
            motorFR.setPower(1);
            motorBL.setPower(1);
            motorBR.setPower(1);

            sleep(200);
            motorFL.setPower(0);
            motorFR.setPower(0);
            motorBL.setPower(0);
            motorBR.setPower(0); */
            // go right



        }
    }}
