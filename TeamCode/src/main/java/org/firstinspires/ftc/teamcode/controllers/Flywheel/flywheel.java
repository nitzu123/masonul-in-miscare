package org.firstinspires.ftc.teamcode.controllers.Flywheel;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class flywheel {

    private DcMotorEx m1,m2;
    private double encodercpm=28;
    private double ks=0.065440,kv=0.000179,kp=0.004780;

    public flywheel(HardwareMap hwmap){
        m2=hwmap.get(DcMotorEx.class,"flywheel1");
        m1=hwmap.get(DcMotorEx.class,"flywheel2");
        m2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        m1.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        m2.setDirection(DcMotorEx.Direction.REVERSE);
    }

    public double getTicks(){
        return m2.getVelocity();
    }

    public double getrpm(){
        return Math.abs(m1.getVelocity()) * 60.0 / encodercpm;
    }
    public void setPower(double power){
        m2.setPower(power);
    }
    public void setRPM(double targetrpm){
        double eroare=targetrpm-getrpm();
        double ff=(kv*targetrpm)+ks;
        double fb=eroare*kp;
        double power=ff+fb;

        setPower(power);
    }


}
