package org.firstinspires.ftc.teamcode.controllers.Flywheel;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
public class kStuner{
    flywheel flywheel=new flywheel();
    public static double ks=0;

    double[] valori={0.01,0.001,0.0001,0.00001,0.000001};
    int i=3;

    @Override
    public void init(){
        flywheel.init(hardwareMap);
    }

    @Override
    public void loop(){

        if(gamepad1.dpadRightWasPressed() && i<4)i++;
        if(gamepad1.dpadLeftWasPressed() && i>0)i--;

        double curent=valori[i];
        if(gamepad1.dpadUpWasPressed())ks+=curent;
        if(gamepad1.dpadDownWasPressed())ks-=curent;

        flywheel.setPower(ks);
        telemetry.addData("pas","%.6f",curent);
        telemetry.addData("ks","%.6f",ks);
        telemetry.addData("RPM",flywheel.getrpm());
        telemetry.addData("Ticks per second",flywheel.getTicks());
        telemetry.addData("Encoder position", flywheel.getPosition());

    }
}
