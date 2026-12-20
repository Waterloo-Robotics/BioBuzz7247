package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="Shoot + Shoot + Park", group="Robot")
public class ShootUnderShootPark extends LinearOpMode {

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
            // speed up flywheel
            flywheel.setPower(-0.5);
            sleep(4400);

            // transfer
            intake.setPower(1);
            transfer.setPower(1);
            sleep(200);

            intake.setPower(0);
            transfer.setPower(0);
            sleep(1500);

            intake.setPower(1);
            transfer.setPower(1);
            sleep(200);

            intake.setPower(0);
            transfer.setPower(0);
            sleep(1500);

            intake.setPower(1);
            transfer.setPower(1);
            sleep(500);

            intake.setPower(0);
            transfer.setPower(0);
            flywheel.setPower(-0.54);
            sleep(1500);

            intake.setPower(1);
            transfer.setPower(1);
            sleep(2000);

            // turn off after launching
            flywheel.setPower(0);
            intake.setPower(0);
            transfer.setPower(0);
            sleep(1000);

            // -=-=-==--=-==--=-=-=-==-=- END OF FIRST SHOT
            motorFL.setPower(-0.3);
            motorFR.setPower(-0.3);
            motorBL.setPower(-0.3);
            motorBR.setPower(-0.3);
            intake.setPower(1);
            transfer.setPower(0.3);
            sleep(800);

            // 360
            motorBR.setPower(-0.5);
            motorFR.setPower(-0.5);
            motorFL.setPower(0.5);
            motorBL.setPower(0.5);
            sleep(1250);

//            // forward over field
          motorFL.setPower(1);
          motorBL.setPower(1);
          motorBR.setPower(1);
          motorFR.setPower(1);
          intake.setPower(1);
          transfer.setPower(0.3);
          sleep(1500);

        // stop
        motorFL.setPower(0);
        motorFR.setPower(0);
        motorBL.setPower(0);
        motorBR.setPower(0);
        transfer.setPower(0);
        sleep(500);

            // 360 -=-=--= in wrong spot, moved
          /*  motorBR.setPower(-motorPower);
            motorFR.setPower(-motorPower);
            motorFL.setPower(motorPower);
            motorBL.setPower(motorPower);
            sleep(1200); */

//            // get against wall
//            motorBR.setPower(-motorPower);
//            motorFR.setPower(-motorPower);
//            motorFL.setPower(-motorPower);
//            motorBL.setPower(-motorPower);
//            sleep(1000);
//
//
//            // =--=-=-==-=----SECOND SHOT----==-=-=--==-=-=-=
//            motorFL.setPower(0);
//            motorFR.setPower(0);
//            motorBL.setPower(0);
//            motorBR.setPower(0);
//            sleep(100);
//            // speed up flywheel
//           flywheel.setPower(-0.48);
//            sleep(4000);
//
//            // transfer
//            intake.setPower(1);
//            transfer.setPower(1);
//            sleep(2000);
//
//            // turn off after launching
//            flywheel.setPower(0);
//            transfer.setPower(0);
//            intake.setPower(0);
//            sleep(200);
//
//            // END OF SECOND SHOT -==-=--=-==--=
//
//            // forward to pass flower
//            motorBR.setPower(-0.3);
//            motorFR.setPower(-0.3);
//            motorFL.setPower(-0.3);
//            motorBL.setPower(-0.3);
//            sleep(800);
//
//            motorBR.setPower(0);
//            motorFR.setPower(0);
//            motorFL.setPower(0);
//            motorBL.setPower(0);
//            sleep(100);
//
//            // turn right
//            motorBL.setPower(0);
//            motorFL.setPower(0);
//            motorBR.setPower(-1);
//            motorFR.setPower(-1);
//            sleep(900);
//
//            // Park
//            motorBR.setPower(-0.9);
//            motorFR.setPower(-0.9);
//            motorFL.setPower(-0.9);
//            motorBL.setPower(-0.9);
//            sleep(300);
//
//
//          /*  sleep(500);
//
//            motorFL.setPower(1);
//            motorFR.setPower(1);
//            motorBL.setPower(1);
//            motorBR.setPower(1);
//
//            sleep(200);
//            motorFL.setPower(0);
//            motorFR.setPower(0);
//            motorBL.setPower(0);
//            motorBR.setPower(0); */
//            // go right



        }
    }}
