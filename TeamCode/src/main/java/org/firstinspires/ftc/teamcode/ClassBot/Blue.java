package org.firstinspires.ftc.teamcode.ClassBot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp
public class Blue extends OpMode {

    FlyWheel wheel = new FlyWheel();
    drvTrainMech mech = new drvTrainMech();
    intakeBench inta = new intakeBench();

    @Override
    public void init() {
        wheel.init(hardwareMap);
        mech.init(hardwareMap);
        inta.init(hardwareMap);
    }

    @Override
    public void loop() {
        mech.drive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

        if(gamepad1.left_stick_y == 0 && gamepad1.left_stick_x == 0 && gamepad1.right_stick_x == 0) {
            mech.stop();
        }

        if(gamepad1.a) {
            wheel.setMotorRPM(900);
        } else if (gamepad1.b) {
            wheel.setMotorRPM(1200);
        }

        if(gamepad1.left_trigger_pressed) {
            inta.activateIntakes();
        }
        else if(gamepad1.right_trigger_pressed) {
            inta.revIntake();
        }
        else {
            inta.stopIntake();
        }
    }
}

