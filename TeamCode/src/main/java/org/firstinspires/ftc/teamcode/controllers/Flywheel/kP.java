package org.firstinspires.ftc.teamcode.controllers.Flywheel;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

public class kP extends OpMode {
    flywheel flywheel = new flywheel();
    public static double kv = 0.01;
    public double ks = 0.17;
    public double kp = 0.0;
    public double goalrpm = 1500;

    double[] valori = {0.01, 0.001, 0.0001, 0.00001, 0.000001};
    int i = 3;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop() {

        if (gamepad1.a) goalrpm = 1500;
        if (gamepad1.b) goalrpm = 800;

        if (gamepad1.dpadRightWasPressed() && i < 4) i++;
        if (gamepad1.dpadLeftWasPressed() && i > 0) i--;

        double curent = valori[i];
        if (gamepad1.dpadUpWasPressed()) kv += curent;
        if (gamepad1.dpadDownWasPressed()) kv -= curent;

        double feedforward = (kv * goalrpm) + ks;
        double eroare = goalrpm - flywheel.getrpm();
        double feedback = eroare * kp;
        flywheel.setPower(feedback + feedforward);

        telemetry.addData("Step", "&.6f", curent);
        telemetry.addData("kp", "&.6f", kp);
        telemetry.addData("RPM", flywheel.getrpm());
        telemetry.addData("rpm", flywheel.getrpm());
    }
}
