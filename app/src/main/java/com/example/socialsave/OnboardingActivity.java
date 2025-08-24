package com.example.socialsave;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.PagerAdapter;
import android.view.ViewGroup;
import android.widget.Toast;

import com.example.socialsave.R;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private LinearLayout dotsIndicator;
    private Button signUpButton;
    private TextView termsText;
    private PagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        Button signUpButton = findViewById(R.id.sign_up_button);
        signUpButton.setOnClickListener(view -> {
            // Inflate the activity_main layout
            LayoutInflater inflater = LayoutInflater.from(OnboardingActivity.this);
            View mainView = inflater.inflate(R.layout.activity_main, null);

            // Replace the current content view with the activity_main layout
            setContentView(mainView);
        });

        // Initialize UI components
        viewPager = findViewById(R.id.view_pager);
        dotsIndicator = findViewById(R.id.dots_indicator);
        signUpButton = findViewById(R.id.sign_up_button);
        termsText = findViewById(R.id.terms_text);

        // Set the ViewPager adapter
        pagerAdapter = new PagerAdapter() {
            @Override
            public int getCount() {
                return 3;
            }

            @Override
            public boolean isViewFromObject(View view, Object object) {
                return view == object;
            }

            @Override
            public Object instantiateItem(ViewGroup container, int position) {
                View view;
                ImageView imageView;
                TextView textView;

                if (position == 0) {
                    view = getLayoutInflater().inflate(R.layout.slide_one, container, false);
                    imageView = view.findViewById(R.id.slide_image);
                    textView = view.findViewById(R.id.slide_text);
                    imageView.setImageResource(R.drawable.image1);
                    textView.setText("This is the first slide.");
                } else if (position == 1) {
                    view = getLayoutInflater().inflate(R.layout.slide_two, container, false);
                    imageView = view.findViewById(R.id.slide_image);
                    textView = view.findViewById(R.id.slide_text);
                    imageView.setImageResource(R.drawable.image1);
                    textView.setText("This is the second slide.");
                } else {
                    view = getLayoutInflater().inflate(R.layout.slide_three, container, false);
                    imageView = view.findViewById(R.id.slide_image);
                    textView = view.findViewById(R.id.slide_text);
                    imageView.setImageResource(R.drawable.image1);
                    textView.setText("This is the third slide.");
                }

                container.addView(view);
                return view;
            }
            @Override
            public void destroyItem(ViewGroup container, int position, Object object) {
                container.removeView((View) object);
            }
        };

        viewPager.setAdapter(pagerAdapter);


        setUpDotsIndicator();

        // Listen for page changes to update dots
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                updateDotsIndicator(position);
            }

            @Override
            public void onPageSelected(int position) {
                updateDotsIndicator(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {}
        });
    }
    public void onSignUpButtonClick(View view) {
        Intent intent = new Intent(this, SignUp.class); // Intent to open SignUpActivity
        startActivity(intent); // Start the SignUpActivity
    }

    private void setUpDotsIndicator() {
        for (int i = 0; i < 3; i++) {
            TextView dot = new TextView(this);
            dot.setLayoutParams(new LinearLayout.LayoutParams(20, 20));
            dot.setPadding(5, 0, 5, 0);
            dot.setText("•");
            dot.setTextSize(20);
            dot.setTextColor(getResources().getColor(android.R.color.white));

            if (i == 0) {
                dot.setBackgroundResource(R.drawable.dot_active);
            } else {
                dot.setBackgroundResource(R.drawable.dot_inactive);
            }

            dotsIndicator.addView(dot);
        }
    }

    private void updateDotsIndicator(int position) {
        for (int i = 0; i < dotsIndicator.getChildCount(); i++) {
            TextView dot = (TextView) dotsIndicator.getChildAt(i);
            if (i == position) {
                dot.setBackgroundResource(R.drawable.dot_active);
            } else {
                dot.setBackgroundResource(R.drawable.dot_inactive);
            }
        }
    }
}

