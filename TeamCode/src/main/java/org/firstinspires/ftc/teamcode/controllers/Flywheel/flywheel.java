package org.firstinspires.ftc.teamcode.controllers.Flywheel;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class flywheel {

    private DcMotorEx m1;
    private double ticksPerRev = 723.24;
    private double ks=0.065440,kv,kp;
    public void init(HardwareMap hwmap){
        m1=hwmap.get(DcMotorEx.class,"flywheel1");
        m1.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        m1.setDirection(DcMotorEx.Direction.REVERSE);
    }

    public double getTicks(){
        return m1.getVelocity();
    }

    public double getrpm(){
        return Math.abs(m1.getVelocity()) * 60.0 / ticksPerRev;
    }
    public void setPower(double power){
        m1.setPower(power);
    }

    public void stop(){
        m1.setPower(0);
    }
    public void setRPM(double targetrpm){
        double eroare=targetrpm-getrpm();
        double ff=(kv*targetrpm)+ks;
        double fb=eroare*kp;
        double power=ff+fb;

        setPower(power);
    }


}
