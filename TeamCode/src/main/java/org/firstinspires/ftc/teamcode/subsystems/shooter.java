package org.firstinspires.ftc.teamcode.subsystems;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.robocol.Command;

public class shooter {

    private DcMotorEx shooter;
    public enum Mode {
        ON, OFF
    }

    public Mode mode = Mode.OFF;
    public shooter(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(com.qualcomm.robotcore.hardware.DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
    public Command periodic()
    {
        return infinite(() ->{
            switch (mode)
            {
                case ON:
                    shooter.setPower(0.8);
                    break;
                case OFF:
                    shooter.setPower(0);
                    break;
            }
        });
    }

}
