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

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

// STAGE 2 imports (uncomment when you paste in the ForesightConfig):
 import com.pedropathing.algorithm.Foresight;
 import com.pedropathing.algorithm.ForesightConfig;
 import com.pedropathing.controllers.Controller;
 import com.pedropathing.math.Matrix;
 import com.pedropathing.math.Vector2D;
 import com.pedropathing.revhub.drivetrains.Mecanum;
 import com.pedropathing.revhub.localizers.PinpointLocalizer;

public class Constants {

    // ---- STEP 1: DRIVETRAIN ----------------------------------------------
    // Starting values come from your TeleOp/Auto_shoot code. Run the
    // Mecanum Tuner to CONFIRM them, and paste its output over this block
    // if anything differs.
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("motorFL");
        c.frontRightName.set("motorFR");
        c.backLeftName.set("motorBL");
        c.backRightName.set("motorBR");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // ---- STEP 2: PINPOINT ------------------------------------------------
    // The offsets and directions below are PLACEHOLDERS from your old code.
    // Replace this whole block with the Pinpoint Tuner's output.
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(2.3663513679950023);
        c.yPodOffset.set(2.4030736675346573);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    // ---- STEP 3: FORESIGHT (path-following gains) ------------------------
    // Leave this out until you have run the Foresight Tuner. Then paste the
    // tuner's "public static ForesightConfig foresightConfig = ..." block here.
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.23278484367687324);
                Controller secondaryTranslationalForward = Controller.proportional(0.08600777961302392);
                Controller primaryTranslationalLateral = Controller.proportional(0.3226988099312186);
                Controller secondaryTranslationalLateral = Controller.proportional(0.11922858759857789);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017113561295039364));
                c.brake.set(Controller.proportionalFeedforward(0.014546527100783458));

                c.headingFeedback.set(Controller.proportional(1.5613492830761586));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06756279835970809, 0.0014357971901563355));

                c.linearBrakeCoefficients.set(Matrix.diag(0.09650597559193866, 0.08117878888996259));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0010703806628723953, 0.001273380497681331));

                c.maxAchievableForwardVelocity.set(63.560908254437834);
                c.maxAchievableStrafeVelocity.set(52.616647247107814);
                c.naturalForwardDeceleration.set(37.26800741159302);
                c.naturalStrafeDeceleration.set(58.61804210366403);
            }
    );
    // ---- Follower factory used by your autos -----------------------------
    // STAGE 1: returns null, so don't run an auto yet.
    // STAGE 2: delete "return null;" and uncomment the line below it.
    public static Follower create(HardwareMap h) {
//        return null;
         return new Follower(new PinpointLocalizer(h, localizerConfig),
                 new Mecanum(h, drivetrainConfig), new Foresight(foresightConfig));
    }


}
