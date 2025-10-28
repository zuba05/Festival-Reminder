package com.example.festivalreminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btn_search;
    EditText edit_inputname;
    DatePicker date_p;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_search = findViewById(R.id.button_search);
        edit_inputname = findViewById(R.id.edit_inputname);
        date_p = findViewById(R.id.datePicker_date);

        // Adding click animation to the button
        final Animation buttonClickAnimation = AnimationUtils.loadAnimation(this, R.anim.button_click_animation);

        btn_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btn_search.startAnimation(buttonClickAnimation);  // Start the animation

                // Collect user inputs
                String userName = edit_inputname.getText().toString();
                int year = date_p.getYear();
                int month = date_p.getMonth();
                int day = date_p.getDayOfMonth();

                // Pass data to the next activity
                Intent intent = new Intent(MainActivity.this, FestivalDetailActivity.class);
                intent.putExtra("name", userName);
                intent.putExtra("year", year);
                intent.putExtra("month", month);
                intent.putExtra("day", day);
                startActivity(intent);
            }
        });
    }
}
