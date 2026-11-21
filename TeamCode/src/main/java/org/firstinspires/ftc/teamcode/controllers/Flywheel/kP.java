package org.firstinspires.ftc.teamcode.controllers.Flywheel;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.controllers.intakeController;

public class kP{
    private intakeController intake;

    flywheel flywheel = new flywheel();
    public static double kv = 0.000179;
    public double ks = 0.075440;
    public double kp = 0.004580;
    public double goalrpm = 3800;

    double[] valori = {0.01, 0.001, 0.0001, 0.00001, 0.000001};
    int i = 3;

    @Override
    public void init() {
        flywheel.init(hardwareMap);
        intake=new intakeController(hardwareMap);

    }

    @Override
    public void loop() {

        if (gamepad1.a)     intake.putere(gamepad1);



        if (gamepad1.dpadRightWasPressed() && i < 4) i++;
        if (gamepad1.dpadLeftWasPressed() && i > 0) i--;

        double curent = valori[i];
        if (gamepad1.dpadUpWasPressed()) kp += curent;
        if (gamepad1.dpadDownWasPressed()) kp-= curent;

        double feedforward = (kv * goalrpm) + ks;
        double eroare = goalrpm - flywheel.getrpm();
        double feedback = eroare * kp;
        flywheel.setPower(feedback + feedforward);

        telemetry.addData("Step", "%.6f", curent);
        telemetry.addData("kp", "%.6f", kp);
        telemetry.addData("RPM", flywheel.getrpm());
        telemetry.addData("rpm", flywheel.getrpm());
    }
}
