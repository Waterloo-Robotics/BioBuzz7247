package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    public static MecanumConfig drivetrainConfig = new MecanumConfig()
            .leftFrontMotorName("motorFL")
            .leftRearMotorName("motorBL")
            .rightFrontMotorName("motorFR")
            .rightRearMotorName("motorBR")
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD);

    public static PinpointConfig localizerConfig = new PinpointConfig()
            .hardwareMapName("pinpoint")
            .podType(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD)
            .xPodDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            .yPodDirection(GoBildaPinpointDriver.EncoderDirection.FORWARD)
            .xPodOffset(-3.307)
            .yPodOffset(-6.614);

    // Starter placeholders — replace these after running Foresight AutoTune
    public static ForesightConfig foresightConfig = new ForesightConfig()
            .maxVelocity(50)
            .maxAcceleration(50)
            .translationalPIDF(0.1, 0, 0.01, 0)
            .headingPIDF(1.0, 0, 0.05, 0);

    public static Follower create(HardwareMap h) {
        return new Follower(
                new Mecanum(h, drivetrainConfig),
                new PinpointLocalizer(h, localizerConfig),
                new Foresight(foresightConfig)
        );
    }
}
