package org.firstinspires.ftc.teamcode.LiuPath;
import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class LiuFile { //Includes pauses for paths 1,2, and 3.
    // Parking isn't really the right spot, but it's fine.


    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56, 8, 90);
    private final Pose path1 = poseFactory.of(56.1965, 32.4625, 90);
    private final Pose point2Start = poseFactory.of(56.1965, 32.4625, 90);
    private final Pose point2 = poseFactory.of(10.1459, 14.8252, 270);
    private final Pose point2Control1 = poseFactory.of(22.7255, 46.9911, 0);
    private final Pose point3Start = poseFactory.of(10.1459, 14.8252, 270);
    private final Pose point3 = poseFactory.of(55.8232, 32.3591, 90);
    private final Pose point3Control1 = poseFactory.of(45.8128, 2.5548, 0);
    private final Pose point4 = poseFactory.of(108.2747, 11.5034, 90);

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.curve(point3Start, point3Control1, point3).linear(point3Start, point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }
}


