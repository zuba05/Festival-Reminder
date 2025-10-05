package com.example.festivalreminder;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

        btn_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FestivalDetailActivity.class);
                intent.putExtra("name", edit_inputname.getText().toString());
                intent.putExtra("year", date_p.getYear());
                intent.putExtra("month", date_p.getMonth());
                intent.putExtra("day", date_p.getDayOfMonth());
                startActivity(intent);
            }
        });
    }
}