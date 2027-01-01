package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.PinpointTuner;
import org.firstinspires.ftc.teamcode.pedro.procedures.Tests;

// STAGE 2 imports (uncomment with the ForesightTuner and Foresight lines below):
 import com.pedropathing.algorithm.Foresight;
 import org.firstinspires.ftc.teamcode.pedro.procedures.ForesightTuner;

public class Tuning {

    @Tuner
    public static Procedure mecanumTuner() {

        return new MecanumTuner();
    }

    @Tuner
    public static Procedure pinpointTuner() {
        return new PinpointTuner();
    }

    // STEP 3 (STAGE 2): path-following gains. Needs drivetrainConfig and
    // localizerConfig to be correct first. Uncomment after Step 2 passes the tests.
     @Tuner
     public static Procedure foresightTuner() {
         return new ForesightTuner(
                 hardwareMap -> new PinpointLocalizer(hardwareMap, Constants.localizerConfig),
                 hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig));
     }

    @Tuner
    public static Procedure tests() {
        return new Tests(hardwareMap -> new Mecanum(hardwareMap, Constants.drivetrainConfig), (hardwareMap -> new PinpointLocalizer(hardwareMap, Constants.localizerConfig)), () -> new Foresight(Constants.foresightConfig));
    }
}
