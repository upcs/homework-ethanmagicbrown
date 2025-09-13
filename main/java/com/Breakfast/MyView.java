//Ethan Brown

package com.Breakfast;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;

import androidx.annotation.NonNull;

public class MyView extends SurfaceView{
    public MyView(Context context, AttributeSet attrs) {
        super(context, attrs);
        //THIS IS CRAZY
        setWillNotDraw(false);
    }
    @Override
    public void onDrawForeground(@NonNull Canvas canvas)
    {

        Plate P = new Plate(255,0,0);
        P.draw(canvas);

        LeftBacon LeftB = new LeftBacon(150,75,0);
        LeftB.draw(canvas);

        RightBacon RightB = new RightBacon(150,80,0);
        RightB.draw(canvas);

        Napkin N = new Napkin(255,255,255);
        N.draw(canvas);

        Eggs E = new Eggs (255,255,0);
        E.draw(canvas);

        Pancake Pan = new Pancake (255,253,208);
        Pan.draw(canvas);
    }

    }

