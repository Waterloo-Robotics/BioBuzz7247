package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import static com.pedropathing.api.Paths.line;

// loop() is still the main container: each pass updates the follower and runs one
// small step of the current state. Nothing blocks.
@Autonomous(name = "Auto_Pedro", group = "Robot")
public class Auto_Pedro extends OpMode {

    // ---- PASTE VISUALIZER POINTS HERE ------------------------------------
    // Pedro headings are RADIANS, so wrap degrees with Math.toRadians().
    // START must be where the robot really sits on the field. For a first test,
    // 0,0,0 plus a short move is fine; switch to real field coordinates once
    // the Line test works.
    static final Pose START = new Pose(0, 0, Math.toRadians(0));
    static final Pose SHOOT_SPOT = new Pose(29.09, -66.53, Math.toRadians(0));
    // ----------------------------------------------------------------------

    static final double LAUNCHER_POWER = 0.75;
    static final double INTAKE_FEED_POWER = -1;
    static final double SPIN_UP_SEC = 1.5;
    static final double FEED_SEC = 2.0;

    private enum State { DRIVE_TO_SHOOT, SPIN_UP, FEED, DONE }
    private State state = State.DRIVE_TO_SHOOT;
    private final ElapsedTime stateTimer = new ElapsedTime();

    private Follower follower;
    private Path toShoot;
    private DcMotor intakeMotor, launcherMotor;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        assert follower != null;
        follower.setPose(START);

        intakeMotor = hardwareMap.get(DcMotor.class, "intakeMotor");
        launcherMotor = hardwareMap.get(DcMotor.class, "launcherMotor");

        // One path per move. .constant(h) holds a fixed heading;
        // .tangent() faces along the path.
        toShoot = line(START, SHOOT_SPOT).constant(SHOOT_SPOT.heading());

        telemetry.addLine("Initialization Completed");
    }

    @Override
    public void start() {
        follower.follow(toShoot);
        stateTimer.reset();
    }

    @Override
    public void loop() {
        follower.update();   // must run every loop

        switch (state) {
            case DRIVE_TO_SHOOT:
                if (follower.atParametricEnd()) setState(State.SPIN_UP);
                break;
            case SPIN_UP:
                launcher(true);
                if (stateTimer.seconds() > SPIN_UP_SEC) setState(State.FEED);
                break;
            case FEED:
                launcher(true);
                intake(true);
                if (stateTimer.seconds() > FEED_SEC) setState(State.DONE);
                break;
            case DONE:
                launcher(false);
                intake(false);
                break;
        }

        telemetry.addData("State", state);
        // Add a pose readout once you confirm the Follower's pose getter name in
        // the Pedro javadocs (the Quickstart tests only use setPose, not a getter).
    }

    @Override
    public void stop() {
        launcher(false);
        intake(false);
    }

    private void setState(State next) {
        state = next;
        stateTimer.reset();
    }

    public void launcher(boolean on) {
        launcherMotor.setPower(on ? LAUNCHER_POWER : 0);
    }

    public void intake(boolean feed) {
        intakeMotor.setPower(feed ? INTAKE_FEED_POWER : 0);
    }

    public class PedroPaths {

        private final PoseFactory poseFactory = PoseFactory.degrees();

        private final Pose start = poseFactory.of(56, 8, 90);
        private final Pose path1 = poseFactory.of(56, 36, 180);
        private final Pose point2 = poseFactory.of(70.5864, 36.0994, -179.6094);
        private final Pose point3 = poseFactory.of(30.926, 36.6453, -0.7885);
        private final Pose point4 = poseFactory.of(30.3787, 72.2554, -89.1195);

        public Path path1() {
            return Paths.line(start, path1).linear(start, path1);
        }

        public Path path2() {
            return Paths.line(path1, point2).reverseTangent();
        }

        public Path path3() {
            return Paths.line(point2, point3).reverseTangent();
        }

        public Path path4() {
            return Paths.line(point3, point4).reverseTangent();
        }
    }
}