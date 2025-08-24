package com.example.socialsave;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.PagerAdapter;

public class MainActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private TextView dot1, dot2, dot3;
    private MyPagerAdapter pagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding); // Make sure this is your layout XML

        viewPager = findViewById(R.id.view_pager);
        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);
        Button signUpButton = findViewById(R.id.sign_up_button);

        // Navigate to activity_main on clicking "sign_up_button"
        signUpButton.setOnClickListener(view -> {
            LayoutInflater inflater = LayoutInflater.from(MainActivity.this);
            View mainView = inflater.inflate(R.layout.activity_main, null);
            setContentView(mainView); // Replace the current view

            // Set click listeners for Login and SignUp buttons in activity_main
            Button btnLogin = mainView.findViewById(R.id.btnLogin);
            Button btnSignup = mainView.findViewById(R.id.btnSignup);

            btnLogin.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, Login.class);
                startActivity(intent);
            });

            btnSignup.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, SignUp.class);
                startActivity(intent);
            });
        });

        // Set the pager adapter
        pagerAdapter = new MyPagerAdapter();
        viewPager.setAdapter(pagerAdapter);

        // Set an OnPageChangeListener to change the active dot
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                // Optionally, implement smooth scrolling behavior here
            }

            @Override
            public void onPageSelected(int position) {
                // Update the dots to reflect the current page
                resetDots();
                switch (position) {
                    case 0:
                        dot1.setBackgroundResource(R.drawable.dot_active);
                        break;
                    case 1:
                        dot2.setBackgroundResource(R.drawable.dot_active);
                        break;
                    case 2:
                        dot3.setBackgroundResource(R.drawable.dot_active);
                        break;
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
                // Optional for handling scroll state changes
            }
        });
    }

    private void resetDots() {
        dot1.setBackgroundResource(R.drawable.dot_inactive);
        dot2.setBackgroundResource(R.drawable.dot_inactive);
        dot3.setBackgroundResource(R.drawable.dot_inactive);
    }

    // PagerAdapter class that binds images and text to each slide
    private class MyPagerAdapter extends PagerAdapter {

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
            // Inflate the layout for the slide
            View view = LayoutInflater.from(container.getContext()).inflate(R.layout.slide_one, container, false);

            // Bind the image and text based on the position
            ImageView imageView = view.findViewById(R.id.slide_image);
            TextView textView = view.findViewById(R.id.slide_text);

            switch (position) {
                case 0:
                    imageView.setImageResource(R.drawable.image1); // Image for slide 1
                    textView.setText("Welcome to SocialSave!"); // Text for slide 1
                    break;
                case 1:
                    imageView.setImageResource(R.drawable.image1); // Image for slide 2
                    textView.setText("Save links from Instagram, YouTube, and more!"); // Text for slide 2
                    break;
                case 2:
                    imageView.setImageResource(R.drawable.image1); // Image for slide 3
                    textView.setText("Access your saved links anytime!"); // Text for slide 3
                    break;
            }

            container.addView(view);
            return view;
        }

        @Override
        public void destroyItem(ViewGroup container, int position, Object object) {
            container.removeView((View) object);
        }
    }
}
