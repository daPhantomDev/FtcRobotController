package org.firstinspires.ftc.teamcode.ClassBot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class intakeBench {
    private DcMotor intake1, intake2, intake3;

    public void init(HardwareMap hwMap) {
        intake1 = hwMap.get(DcMotor.class, "int1");
        intake2 = hwMap.get(DcMotor.class, "int2");
        intake3 = hwMap.get(DcMotor.class, "int3");

        intake1.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        intake3.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void activateIntakes(boolean btn) {
        if(btn) {
            intake1.setPower(0.3);
            intake2.setPower(0.3);
            intake3.setPower(0.3);
        }
        else {
            intake1.setPower(0);
            intake2.setPower(0);
            intake3.setPower(0);
        }
    }
}
