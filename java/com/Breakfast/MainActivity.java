package com.Breakfast;
// Ethan Brown
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MyView myView = findViewById(R.id.surfaceView);

        // Find all the necessary UI components
        SeekBar seekbarRed = findViewById(R.id.seekBarRed);
        TextView redView = findViewById(R.id.textViewRed);
        SeekBar seekbarGreen = findViewById(R.id.seekBarGreen);
        TextView greenView = findViewById(R.id.textViewGreen);
        SeekBar seekbarBlue = findViewById(R.id.seekBarBlue);
        TextView blueView = findViewById(R.id.textViewBlue);
        TextView selectedObjView = findViewById(R.id.SelectedView);

        // Create a SINGLE instance of the Controller, passing all UI components
        Controller controller = new Controller(myView, seekbarRed, seekbarGreen, seekbarBlue, redView, greenView, blueView, selectedObjView);

        // Use this single instance for all listeners
        seekbarRed.setOnSeekBarChangeListener(controller);
        seekbarGreen.setOnSeekBarChangeListener(controller);
        seekbarBlue.setOnSeekBarChangeListener(controller);
        myView.setOnTouchListener(controller);

    }
}