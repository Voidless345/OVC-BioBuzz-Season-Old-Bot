package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class midtake {

    private DcMotorEx midtake;
    public enum Mode
    {
        ON, OFF
    }
    public Mode mode = Mode.OFF;
    public midtake(HardwareMap hardwareMap) {
        midtake = hardwareMap.get(DcMotorEx.class, "midtake");
        midtake.setDirection(DcMotorSimple.Direction.REVERSE);
        midtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        midtake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    public Command periodic()
    {
        return infinite(() ->{
            switch(mode)
            {
                case ON:
                    midtake.setPower(0.8);
                    break;
                case OFF:
                    midtake.setPower(0);
                    break;
            }
        });

    }
}
