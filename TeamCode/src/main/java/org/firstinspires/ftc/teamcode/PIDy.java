package org.firstinspires.ftc.teamcode;

public class PIDy extends Auto_2026_2027{
    double k_p;
    double k_i;
    double k_d;

    PIDy(double k_p, double k_i, double k_d)
    {
        this.k_p = k_p;
        this.k_i = k_i;
        this.k_d = k_d;
    }
    double calculate (double robotPinpointYError_current, double robotPinpointYError_prev, double robotYDerivative)
    {
        double derivative = (robotPinpointYError_current - robotPinpointYError_prev) / robotYDerivative;
        robotPinpointYError_prev = robotPinpointYError_current;
        return (k_p * robotPinpointYError_current) + (k_d * robotYDerivative);
    }
}

