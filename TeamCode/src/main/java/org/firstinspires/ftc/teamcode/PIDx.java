package org.firstinspires.ftc.teamcode;

public class PIDx extends Auto_2026_2027{
    double k_p;
    double k_i;
    double k_d;

    PIDx(double k_p, double k_i, double k_d)
    {
        this.k_p = k_p;
        this.k_i = k_i;
        this.k_d = k_d;
    }
    double calculate (double robotPinpointXError_current, double robotPinpointXError_prev, double robotXDerivative)
    {
        double derivative = (robotPinpointXError_current - robotPinpointXError_prev) / robotXDerivative;
        robotPinpointXError_prev = robotPinpointXError_current;
        return (k_p * robotPinpointXError_current) + (k_d * robotXDerivative);
    }
}
