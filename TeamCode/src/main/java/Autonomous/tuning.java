package Autonomous;

public class tuning {
        // Tuners go here
        @Tuner
        public static Procedure mecanumTuner() {
            return new MecanumTuner();
        }

    }



