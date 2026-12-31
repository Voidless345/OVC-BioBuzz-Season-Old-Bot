package org.firstinspires.ftc.teamcode.subsystems;


import static com.pedropathing.ivy.commands.Commands.infinite;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.robocol.Command;

public class intake {

    private DcMotorEx intake;

    public enum Mode
    {
        ON, OFF
    }
    public Mode mode = Mode.OFF;

    public intake(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.FORWARD);
        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    public Command periodic()
    {
        return infinite(() ->{
            switch (mode)
            {
                case ON:
                    intake.setPower(0.8);
                    break;
                case OFF:
                    intake.setPower(0);
                    break;
            }
        });
    }

}
