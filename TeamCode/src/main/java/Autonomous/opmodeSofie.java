package Autonomous;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Gamepad;
//import com.bylazar.gamepad.GamepadManager;
//import com.bylazar.gamepad.PanelsGamepad;
//import com.bylazar.telemetry.PanelsTelemetry;
//import com.bylazar.telemetry.TelemetryManager;


public class opmodeSofie extends OpMode{

    private DcMotorEx leftFront, leftBack, rightFront, rightBack, intake, midtake, shooter, turret;

    public static Gamepad panelsGamepad;


    @Override
    public void init() {
        leftFront = hardwareMap.get(DcMotorEx.class, "left_front");
        leftBack = hardwareMap.get(DcMotorEx.class, "left_back");
        rightFront = hardwareMap.get(DcMotorEx.class, "right_front");
        rightBack = hardwareMap.get(DcMotorEx.class, "right_back");
        intake = hardwareMap.get(DcMotorEx.class, "intake");
        midtake = hardwareMap.get(DcMotorEx.class, "midtake");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        turret = hardwareMap.get(DcMotorEx.class, "turret");

        leftFront.setDirection(DcMotor.Direction.FORWARD);
        leftBack.setDirection(DcMotor.Direction.FORWARD);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightBack.setDirection(DcMotor.Direction.REVERSE);
        intake.setDirection(DcMotor.Direction.FORWARD);
        midtake.setDirection(DcMotor.Direction.FORWARD);
        shooter.setDirection(DcMotor.Direction.FORWARD);
        turret.setDirection(DcMotor.Direction.FORWARD);

        leftFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        leftBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        rightFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        rightBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        leftFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFront.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightBack.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }

    @Override
    ///Liora's version of the code, how to explain in words?
    public void loop() {
        double y = -panelsGamepad.left_stick_y;
        double x = panelsGamepad.left_stick_x * 1.1;
        double rx = panelsGamepad.right_stick_x;

        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        leftFront.setPower(frontLeftPower);
        leftBack.setPower(backLeftPower);
        rightFront.setPower(frontRightPower);
        rightBack.setPower(backRightPower);

        if (panelsGamepad.right_trigger > 0.1) {
            intake.setPower(panelsGamepad.right_trigger);
            midtake.setPower(panelsGamepad.right_trigger);

        } else if (panelsGamepad.left_trigger > 0.1) {
            intake.setPower(-panelsGamepad.left_trigger); //launching
            midtake.setPower(-panelsGamepad.left_trigger);

        } else {
            intake.setPower(0);
            midtake.setPower(0);
        }

    }
}
