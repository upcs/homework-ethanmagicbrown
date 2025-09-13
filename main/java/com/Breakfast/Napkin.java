//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class Napkin {
    private float rl,rt,rr,rb;
    private Paint color;
    // Constructor
    public Napkin(int r, int g, int b){
        rl = 100;
        rt = 1350;
        rr = 1000;
        rb = 1600;
        color = new Paint();
        color.setARGB(255,r, g, b);

    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawRect(rl,rt,rr,rb,color);
    }

}
