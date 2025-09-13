//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class Plate {
    private float cx,cy,rad;
    private Paint color;
    // Constructor
    public Plate(int r, int g, int b){
        cx = 550;
        cy = 700;
        rad = 500;
        color = new Paint();
        color.setARGB(255,r,g,b);
    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawCircle(cx,cy,rad, color);
    }
}

