package org.firstinspires.ftc.teamcode.controllers;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.controllers.Flywheel.flywheel;
@TeleOp(name="niga")
public class main extends OpMode {
    private controllerMecanum sasiu;
    private intakeController intake;
    private controllerServomasonic servo;
    private flywheel bile;


    public void init(){
        sasiu=new controllerMecanum(hardwareMap);
        intake=new intakeController(hardwareMap);
        servo=new controllerServomasonic(hardwareMap);
        bile=new flywheel(hardwareMap);
    }
    @Override
    public void loop(){
        sasiu.mutautilajul(gamepad1);
        intake.putere(gamepad1);
        servo.misca(gamepad1);
        bile.setRPM(3800);
        }
    }
