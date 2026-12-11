

package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class DriveBase {

    public DcMotor motorFL ;
    public DcMotor motorFR ;
    public DcMotor motorBL ;
    public DcMotor motorBR ;
    public double yaw;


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

}
