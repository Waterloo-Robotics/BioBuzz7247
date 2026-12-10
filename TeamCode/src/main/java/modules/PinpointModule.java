package modules;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

public class PinpointModule {
    GoBildaPinpointDriver pinpoint;
    public Pose2D relative_robot_position;

    public void configurePinpoint(GoBildaPinpointDriver pinpoint) {
        this.pinpoint = pinpoint;
        this.pinpoint.setOffsets(-84.0, -168.0, DistanceUnit.MM);
        this.pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);

        // X and Y positions
        this.pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD,
                //X Top, Y Bottom
                GoBildaPinpointDriver.EncoderDirection.FORWARD);
    }


    public void pinpoint_update() {
        // should be telling robot to store where it is
        // this is also used for field pos estimation
        pinpoint.update();
        double x = pinpoint.getPosX(DistanceUnit.INCH);
        double y = pinpoint.getPosY(DistanceUnit.INCH);
        double rot = pinpoint.getHeading(AngleUnit.DEGREES);

        // this command stores what's above
        this.relative_robot_position = new Pose2D(DistanceUnit.INCH, x, y, AngleUnit.DEGREES, rot);
    }

    public void reset_PP() {
        pinpoint.resetPosAndIMU();
        pinpoint.recalibrateIMU();
    }
}