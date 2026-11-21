package org.firstinspires.ftc.teamcode.controllers;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class controllerServomasonic{

    public Servo servo33;

    private enum stareServo{
        doborat, tapan;
    }
    private double doborat=0.0,tapan=0.25;
    private stareServo stare=stareServo.doborat;
    public  controllerServomasonic(HardwareMap hardwareMap){
        servo33=hardwareMap.get(Servo.class,"servo33");
        servo33.setPosition(doborat);
    }
    public void misca(Gamepad gamepad1){
        if(gamepad1.a)servo33.setPosition(tapan);
        else servo33.setPosition(doborat);
    }
}