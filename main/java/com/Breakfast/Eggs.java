//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class Eggs {
    private float cx,cy,rad;
    private Paint color;
    // Constructor
    public Eggs(int r, int g, int b){
        cx = 350;
        cy = 400;
        rad = 80;
        color = new Paint();
        color.setARGB(255,r,g,b);
    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawCircle(cx,cy,rad, color);
    }
}

