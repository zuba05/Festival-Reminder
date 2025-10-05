package com.example.festivalreminder;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class FestivalDetailActivity extends AppCompatActivity {

    TextView txt_getname, txt_getdate, txt_contentsfes;
    ImageView img_festival;

    int[] imgarr = {R.drawable.moon, R.drawable.christmas, R.drawable.new_year};
    int[] contentarr = {R.string.Mid_Autumn_Festival, R.string.Christmas, R.string.New_Year};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_festival_detail);

        txt_getname = findViewById(R.id.textView_getname);
        txt_getdate = findViewById(R.id.textView_getdate);
        txt_contentsfes = findViewById(R.id.textView_contentsfes);
        img_festival = findViewById(R.id.imageView_img_festival);

        String str1 = getIntent().getStringExtra("name");
        int myyear = getIntent().getIntExtra("year", 0);
        int mymonth1 = getIntent().getIntExtra("month", 0);
        int mymonth = mymonth1 + 1;
        int myday = getIntent().getIntExtra("day", 0);

        txt_getname.setText("Hello " + str1);
        txt_getdate.setText("Your chosen date is: " + myyear + "-" + mymonth + "-" + myday);

        int index = find(mymonth, myday);
        if (index >= 0) {
            img_festival.setImageResource(imgarr[index]);
            txt_contentsfes.setText(contentarr[index]);
        } else {
            txt_contentsfes.setText("No major festival on this date.");
            img_festival.setImageResource(R.drawable.special);
        }
    }

    public static int find(int m, int d) {
        if (m == 10 && d == 6) {
            return 0;
        } else if (m == 12 && d == 25) {
            return 1;
        } else if (m == 1 && d == 1) {
            return 2;
        } else {
            return -1;
        }
    }
}