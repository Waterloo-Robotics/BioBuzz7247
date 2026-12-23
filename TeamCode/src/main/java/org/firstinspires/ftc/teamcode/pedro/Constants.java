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
        c.xPodOffset.set(2.4859375322889936);
        c.yPodOffset.set(-5.801581435727397);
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
                Controller primaryTranslationalForward = Controller.proportional(0.27358154746436847);
                Controller secondaryTranslationalForward = Controller.proportional(0.10108107155450143);
                Controller primaryTranslationalLateral = Controller.proportional(0.45788545558623645);
                Controller secondaryTranslationalLateral = Controller.proportional(0.16917644091440728);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.01547291211146179));
                c.brake.set(Controller.proportionalFeedforward(0.01315197529474252));

                c.headingFeedback.set(Controller.proportional(1.7121054317177702));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06848995962001385, 0.005371790522601758));

                c.linearBrakeCoefficients.set(Matrix.diag(0.07558441540916451, 0.08480007454394156));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.002908960291397771, 0.0030133162487065686));

                c.maxAchievableForwardVelocity.set(63.710626774841366);
                c.maxAchievableStrafeVelocity.set(53.958792263800675);
                c.naturalForwardDeceleration.set(21.97251199350523);
                c.naturalStrafeDeceleration.set(30.86482578861518);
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
