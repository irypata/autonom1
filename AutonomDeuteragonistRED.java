package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "DeuteragonistRED")
public class AutonomDeuteragonistRED extends Robot {
    private Follower follower;
    private final Pose start = mirrorComplet(86, 14, 90);
    private final Pose path1 = mirrorComplet(94.3845, 7.0417, 90);
    private final Pose path1Control1 = mirrorComplet(97.8638, 18.0492, 0);
    private final Pose point2Start = mirrorComplet(94.3845, 7.0417, 90);
    private final Pose point2 = mirrorComplet(86.1016, 13.874, 90);
    private final Pose point2Control1 = mirrorComplet(97.8799, 18.0147, 0);
    private final Pose point3Start = mirrorComplet(86.1016, 13.874, 90);
    private final Pose point3 = mirrorComplet(132.6308, 25.1606, 90);

    public Path path1() {
        return Paths.curve(start, path1Control1, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.curve(point2Start, point2Control1, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point3Start, point3).linear(point3Start, point3);
    }

    public Command autoRoutine() {
        return sequential(
                waitMs(7000),
                shoot(),
                follow(follower, path1()),
                intake(),
                follow(follower, path2()),
                shoot(),
                follow(follower, path3())
        );
    }

    @Override
    public void runOpMode() {
        initRobot();
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        waitForStart();
        schedule(autoRoutine());

        while(opModeIsActive()) {
            follower.update();
            Scheduler.execute();
        }
    }
}
