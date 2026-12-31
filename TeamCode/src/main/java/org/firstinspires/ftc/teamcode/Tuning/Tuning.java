package org.firstinspires.ftc.teamcode.Tuning;
import com.pedropathing.tuning.Tuner;
import com.pedropathing.tuning.Procedure;
import com.pedropathing.tuning.MecanumTuner;



public class Tuning {


    @Tuner
    public static Procedure mecanumTuner() {
        return new MecanumTuner();
    }

}



