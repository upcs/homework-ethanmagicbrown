//Ethan Brown

package com.Breakfast;

import android.os.Bundle;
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
        SeekBar seekbarRed = findViewById(R.id.seekBarRed);
        TextView RedView = findViewById(R.id.textViewRed);
        Controller Red = new Controller(RedView);
        seekbarRed.setOnSeekBarChangeListener(Red);

        SeekBar seekbarGreen = findViewById(R.id.seekBarGreen);
        TextView GreenView = findViewById(R.id.textViewGreen);
        Controller Green = new Controller(GreenView);
        seekbarGreen.setOnSeekBarChangeListener(Green);

        SeekBar seekbarBlue = findViewById(R.id.seekBarBlue);
        TextView BlueView = findViewById(R.id.textViewBlue);
        Controller Blue = new Controller(BlueView);
        seekbarBlue.setOnSeekBarChangeListener(Blue);

    }
}
