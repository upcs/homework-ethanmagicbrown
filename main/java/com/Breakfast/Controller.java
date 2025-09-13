//Ethan Brown

package com.Breakfast;


import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

public class Controller implements SeekBar.OnSeekBarChangeListener, View.OnClickListener{

    private TextView ColorView;

    private int num = 0;

    public Controller(TextView SV)
    {
        ColorView =SV;
    }
    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
        ColorView.setText(""+i);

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
        num = num +1;
        bottomButton.setText("you clicked me "+num +" times!");
    }

}
