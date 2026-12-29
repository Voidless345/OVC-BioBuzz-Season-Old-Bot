package subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class midtake {

    private DcMotorEx midtake;
    public midtake(HardwareMap hardwareMap) {
        midtake = hardwareMap.get(DcMotorEx.class, "midtake");
        midtake.setDirection(DcMotorSimple.Direction.REVERSE);
        midtake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        midtake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }
}
