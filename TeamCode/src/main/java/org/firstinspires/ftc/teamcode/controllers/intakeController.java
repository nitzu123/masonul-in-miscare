package org.firstinspires.ftc.teamcode.controllers;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intakeController {
    private DcMotor transfer,intake;

    public intakeController(HardwareMap hardwareMap){
        transfer=hardwareMap.get(DcMotor.class,"transfer");
        intake=hardwareMap.get(DcMotor.class,"intake");
        intake.setDirection(DcMotorSimple.Direction.REVERSE);
        transfer.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void putere(Gamepad gamepad1){
        if(gamepad1.rightBumperWasPressed()){
            intake.setPower(1);
            transfer.setPower(1);
        }
        else if(gamepad1.rightBumperWasReleased()){
            intake.setPower(0);
            transfer.setPower(0);
        }
    }
}
