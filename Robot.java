package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.eventloop.opmode.*;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

public abstract class Robot extends LinearOpMode {
    ElapsedTime timer = new ElapsedTime();
    DcMotor mfs, mfd, mss, msd, sh0, sh1, mintake, mtransfer;
    ServoImplEx loader;
    boolean lock;
    public void initRobot() {
        mfs = hardwareMap.get(DcMotor.class,"sf");
        mss = hardwareMap.get(DcMotor.class,"ss");
        mfd = hardwareMap.get(DcMotor.class,"df");
        msd = hardwareMap.get(DcMotor.class,"ds");
        sh0 = hardwareMap.get(DcMotor.class,"sh0");
        sh1 = hardwareMap.get(DcMotor.class,"sh1");
        mintake = hardwareMap.get(DcMotor.class,"intake");
        mtransfer = hardwareMap.get(DcMotor.class,"transfer");
        loader = (ServoImplEx) hardwareMap.get(Servo.class,"loader");
        mintake.setDirection(DcMotorSimple.Direction.REVERSE);
        sh1.setDirection(DcMotorSimple.Direction.REVERSE);
        sh0.setDirection(DcMotorSimple.Direction.FORWARD);
        sh0.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        sh1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        mfd.setDirection(DcMotorSimple.Direction.FORWARD);
        msd.setDirection(DcMotorSimple.Direction.FORWARD);
        mfs.setDirection(DcMotorSimple.Direction.REVERSE);
        mss.setDirection(DcMotorSimple.Direction.REVERSE);
        msd.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mfs.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mfd.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        mss.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        timer.milliseconds();
        timer.reset();
    }
    public void shooterON() {
        sh0.setPower(1);
        sh1.setPower(1);
    }
    public void shooterIDLE() {
        sh0.setPower(0.5);
        sh1.setPower(0.5);
    }
    public void shooterOFF() {
        sh0.setPower(0);
        sh1.setPower(0);
    }
    public void intakeON() {
        transferON();
        mintake.setPower(1);
    }
    public void intakeOFF() {
        transferOFF();
        mintake.setPower(0);
    }
    public void transferON() {
        mtransfer.setPower(1);
    }
    public void transferOFF() {
        mtransfer.setPower(0);
    }
    public Command shoot() {
        return sequential(
                instant(this::shooterON),
                waitMs(900),
                instant(this::loaderON),
                instant(this::transferON),
                waitMs(1000),
                instant(this::shooterIDLE),
                instant(this::transferOFF),
                instant(this::loaderOFF)
        );
    }
    public Command intake() {
        return sequential(
                instant(this::intakeON),
                waitMs(500),
                instant(this::intakeOFF)
        );
    }
    public void loaderON() {
        loader.setPosition(1);
    }
    public void loaderOFF() {
        loader.setPosition(0);
    }
    protected final PoseFactory base = PoseFactory.degrees();
    protected Pose mirrorComplet(double x, double y, double heading) {
        return base.of(141.5 - x, 141.5 - y, (heading + 180) % 360);
    }
}
