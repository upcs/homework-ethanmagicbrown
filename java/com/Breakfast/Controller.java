package com.Breakfast;
//Ethan Brown

import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import android.graphics.Canvas;

public class Controller implements SeekBar.OnSeekBarChangeListener, View.OnClickListener, View.OnTouchListener{

    public int LastTouched = 0;


    private boolean isPointInsideCircle(float pointX, float pointY, float circleX, float circleY, float radius) {
        double distance = Math.sqrt(Math.pow(pointX - circleX, 2) + Math.pow(pointY - circleY, 2));
        return distance <= radius;
    }



    private MyView myView;
    private BreakModel breakModel;

    private SeekBar seekbarRed, seekbarGreen, seekbarBlue;
    private TextView textViewRed, textViewGreen, textViewBlue, textViewSelected;

    public Controller(MyView mv, SeekBar sbRed, SeekBar sbGreen, SeekBar sbBlue, TextView tvRed, TextView tvGreen, TextView tvBlue, TextView tvSelected) {
        this.myView = mv;
        this.breakModel = mv.getBreakModel();
        this.seekbarRed = sbRed;
        this.seekbarGreen = sbGreen;
        this.seekbarBlue = sbBlue;
        this.textViewRed = tvRed;
        this.textViewGreen = tvGreen;
        this.textViewBlue = tvBlue;
        this.textViewSelected = tvSelected;
    }
    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        if(seekBar == seekbarRed) {
            textViewRed.setText("Red " + i);
            if(LastTouched==1){
                breakModel.LeftBaconR=i;
            }
            if(LastTouched==2){
                breakModel.RightBaconR=i;
            }
            if(LastTouched==3){
                breakModel.NapkinR=i;
            }
            if(LastTouched==4){
                breakModel.EggsR=i;
            }
            if(LastTouched==5){
                breakModel.PancakeR=i;
            }
            if(LastTouched==6){
                breakModel.PlateR=i;
            }

        }
        else if(seekBar==seekbarGreen) {
            textViewGreen.setText("Green " + i);
            if(LastTouched==1){
                breakModel.LeftBaconG=i;
            }
            if(LastTouched==2){
                breakModel.RightBaconG=i;
            }
            if(LastTouched==3){
                breakModel.NapkinG=i;
            }
            if(LastTouched==4){
                breakModel.EggsG=i;
            }
            if(LastTouched==5){
                breakModel.PancakeG=i;
            }
            if(LastTouched==6){
                breakModel.PlateG=i;
            }
        }
        else if(seekBar==seekbarBlue) {
            textViewBlue.setText("Blue " + i);
            if(LastTouched==1){
                breakModel.LeftBaconB=i;
            }
            if(LastTouched==2){
                breakModel.RightBaconB=i;
            }
            if(LastTouched==3){
                breakModel.NapkinB=i;
            }
            if(LastTouched==4){
                breakModel.EggsB=i;
            }
            if(LastTouched==5){
                breakModel.PancakeB=i;
            }
            if(LastTouched==6){
                breakModel.PlateB=i;
            }
        }
        myView.invalidate();



    }



    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onClick(View view) {
        Button bottomButton = (Button)view;

    }

    @Override
    public boolean onTouch(View view, MotionEvent motionEvent) {
        float touchX = motionEvent.getX();
        float touchY = motionEvent.getY();
        if(touchX > 600 && touchX < 640 && touchY > 300 && touchY < 1000){
            LastTouched=1;
            textViewSelected.setText("LeftBacon");
        }
        else if(touchX > 800 && touchX < 840 && touchY > 400 && touchY < 900){
            LastTouched=2;
            textViewSelected.setText("RightBacon");

        }
        else if(touchX > 100 && touchX < 1000 && touchY > 1350 && touchY < 1600){
            LastTouched=3;
            textViewSelected.setText("Napkin");

        }
        else if (isPointInsideCircle(touchX, touchY, 350, 400, 80)) {
            LastTouched=4;
            textViewSelected.setText("Eggs");

        }
        else if (isPointInsideCircle(touchX, touchY, 320, 780, 200)) {
            LastTouched=5;
            textViewSelected.setText("Pancake");

        }
        else if (isPointInsideCircle(touchX, touchY, 550, 700, 500)&&!(touchX > 600 && touchX < 640 && touchY > 300 && touchY < 1000)&&!(touchX > 800 && touchX < 840 && touchY > 400 && touchY < 900)) {
            LastTouched=6;
            textViewSelected.setText("Plate");
        }

        return true;
    }




}
