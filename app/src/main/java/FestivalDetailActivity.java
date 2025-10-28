package com.example.festivalreminder;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class FestivalDetailActivity extends AppCompatActivity {

    private TextView txt_getname, txt_getdate, txt_contentsfes;
    private ImageView img_festival;
    private ImageButton btn_back;
    private CardView card_result;

    // Updated festival data with correct string references
    private int[] imgarr = {
            R.drawable.moon, R.drawable.christmas, R.drawable.new_year,
            R.drawable.special, R.drawable.special, R.drawable.special
    };

    private int[] contentarr = {
            R.string.mid_autumn_festival, R.string.christmas, R.string.new_year,
            R.string.no_festival, R.string.no_festival, R.string.no_festival
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_festival_detail);

        initializeViews();
        setupBackButton();
        displayUserData();
        checkAndDisplayFestival();
    }

    private void initializeViews() {
        txt_getname = findViewById(R.id.textView_getname);
        txt_getdate = findViewById(R.id.textView_getdate);
        txt_contentsfes = findViewById(R.id.textView_contentsfes);
        img_festival = findViewById(R.id.imageView_img_festival);
        btn_back = findViewById(R.id.button_back);
        card_result = findViewById(R.id.card_result);
    }

    private void setupBackButton() {
        btn_back.setOnClickListener(v -> onBackPressed());
    }

    private void displayUserData() {
        String name = getIntent().getStringExtra("name");
        int year = getIntent().getIntExtra("year", 2024);
        int month = getIntent().getIntExtra("month", 0) + 1;
        int day = getIntent().getIntExtra("day", 1);

        txt_getname.setText(String.format("Hello, %s! 👋", name));
        txt_getdate.setText(String.format("Selected Date: %d-%02d-%02d", year, month, day));
    }

    private void checkAndDisplayFestival() {
        int year = getIntent().getIntExtra("year", 2024);
        int month = getIntent().getIntExtra("month", 0) + 1;
        int day = getIntent().getIntExtra("day", 1);

        int index = findFestival(month, day);

        if (index >= 0 && index < imgarr.length) {
            // Festival found
            img_festival.setImageResource(imgarr[index]);
            txt_contentsfes.setText(contentarr[index]);
        } else {
            // No festival found
            img_festival.setImageResource(R.drawable.special);
            txt_contentsfes.setText(R.string.no_festival);
        }
    }

    private int findFestival(int month, int day) {
        if (month == 1 && day == 1) return 2;  // New Year
        else if (month == 2 && day == 14) return 3;  // Valentine's Day
        else if (month == 10 && day == 6) return 0;  // Mid-Autumn Festival
        else if (month == 12 && day == 25) return 1;  // Christmas
        else if (month == 12 && day == 31) return 4;  // New Year's Eve
        else return -1; // No festival
    }

    private void celebrateFestivalFound() {
        // You can add celebration animations here
        // For now, we'll just show a subtle scale animation
        img_festival.animate().scaleX(1.1f).scaleY(1.1f).setDuration(300)
                .withEndAction(() -> img_festival.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300));
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }
}
