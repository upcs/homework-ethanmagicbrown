package com.Breakfast;
//Ethan Brown
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;

public class MyView extends View{
    private BreakModel breakModel;
    public MyView(Context context, AttributeSet attrs) {
        super(context, attrs);
        //THIS IS CRAZY
        setWillNotDraw(false);

        breakModel = new BreakModel();
    }
    public BreakModel getBreakModel() {
        return breakModel;
    }
    @Override
    public void onDraw(Canvas canvas)
    {

        Plate P = new Plate(breakModel.PlateR,breakModel.PlateG,breakModel.PlateB);
        P.draw(canvas);

        LeftBacon LeftB = new LeftBacon(breakModel.LeftBaconR, breakModel.LeftBaconG, breakModel.LeftBaconB);
        LeftB.draw(canvas);

        RightBacon RightB = new RightBacon(breakModel.RightBaconR, breakModel.RightBaconG, breakModel.RightBaconB);
        RightB.draw(canvas);

        Napkin N = new Napkin(breakModel.NapkinR, breakModel.NapkinG, breakModel.NapkinB);
        N.draw(canvas);

        Eggs E = new Eggs (breakModel.EggsR, breakModel.EggsG, breakModel.EggsB);
        E.draw(canvas);

        Pancake Pan = new Pancake (breakModel.PancakeR, breakModel.PancakeG, breakModel.PancakeB);
        Pan.draw(canvas);
    }



    }
