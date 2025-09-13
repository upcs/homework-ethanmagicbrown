//Ethan Brown

package com.Breakfast;

import android.graphics.Canvas;
import android.graphics.Paint;

public class RightBacon {
    private float rl,rt,rr,rb;
    private Paint color;
    // Constructor
    public RightBacon(int r, int g, int b){
        rl = 800;
        rt = 400;
        rr = 840;
        rb = 900;
        color = new Paint();
        color.setARGB(255,r, g, b);

    }

    // Draw Method
    public void draw(Canvas canvas){
        canvas.drawRect(rl,rt,rr,rb,color);
    }

}
