package org.firstinspires.ftc.teamcode.controllers;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

public class main extends OpMode {
    private controllerMecanum sasiu;
    private intakeController intake;


    public void init(){
        sasiu=new controllerMecanum(hardwareMap);
        intake=new intakeController(hardwareMap);
    }
    @Override
    public void loop(){
        sasiu.mutautilajul(gamepad1);
        intake.putere(gamepad1);
        }
    }
