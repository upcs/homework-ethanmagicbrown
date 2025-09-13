//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class LeftBacon {
    private float rl,rt,rr,rb;
    private Paint color;
    // Constructor
    public LeftBacon(int r, int g, int b){
        rl = 600;
        rt = 300;
        rr = 640;
        rb = 1000;
        color = new Paint();
        color.setARGB(255,r, g, b);

    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawRect(rl,rt,rr,rb,color);
    }

}
