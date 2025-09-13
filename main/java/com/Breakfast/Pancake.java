//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class Pancake {
    private float cx,cy,rad;
    private Paint color;
    // Constructor
    public Pancake(int r, int g, int b){
        cx = 320;
        cy = 780;
        rad = 200;
        color = new Paint();
        color.setARGB(255,r,g,b);
    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawCircle(cx,cy,rad, color);
    }
}

