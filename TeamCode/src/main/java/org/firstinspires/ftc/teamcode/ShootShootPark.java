package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Modules.flywheelModule;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "ShootShootPark", group = "Autonomous")
public class ShootShootPark extends LinearOpMode {

//    private flywheelModule flywheelControl;
//    private DcMotor flywheel;
//    private double flywheelRPM;



    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();



    private final Pose start = poseFactory.of(58.75, 10.75, 90);
    private final Pose point1 = poseFactory.of(58.74, 23.3481, 90.0455);
    private final Pose point2 = poseFactory.of(54.75, 137.75, -88.0025);
    private final Pose point3 = poseFactory.of(60.75, 121.75, -69.444);
    private final Pose point4 = poseFactory.of(10.75, 126.75, -5.7106);

    public Command autoRoutine() {
        return sequential(

//                Flywheel_on(),
                waitMs(6000),
                follow(follower, path1()),
                follow(follower, path2()),
                waitMs(6000),
                follow(follower, path3()),
                follow(follower, path4())
        );
    }

    @Override
    public void runOpMode() {
//        flywheel = hardwareMap.get(DcMotor.class, "flywheel");
//        flywheelControl = new flywheelModule(flywheel);
//        flywheelRPM = 0;
//        flywheel.setDirection(DcMotor.Direction.REVERSE);
//        flywheelRPM = Math.max(0, Math.min(4200, flywheelRPM));
//        flywheelControl.set_speed((int) flywheelRPM);

        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

//    private  Flywheel_on(){
//        flywheelRPM = 2153;
//    }
//    private  Flywheel_off(){
//        flywheelRPM = 0;
//    }

    public Path path1() {
        return Paths.line(start, point1).tangent();
    }

    public Path path2() {
        return Paths.line(point1, point2).reverseTangent();
    }

    public Path path3() {
        return Paths.line(point2, point3).tangent();
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }
}
