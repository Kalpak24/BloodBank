package com.namah.bloodbank;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity2 extends AppCompatActivity {

    Button login,register;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash2);

        ImageView imageView = findViewById(R.id.load_image);
        TextView textBlood = findViewById(R.id.text_blood);
        TextView textPoint = findViewById(R.id.text_point);

        login=findViewById(R.id.btn_login);
        register=findViewById(R.id.btn_register);
        // Animation for moving views upward
        float translationYValue = -300f; // Adjust this to control how far up you want to move

        ObjectAnimator imageMoveUp = ObjectAnimator.ofFloat(imageView, "translationY", 0f, translationYValue);
        ObjectAnimator textBloodMoveUp = ObjectAnimator.ofFloat(textBlood, "translationY", 0f, translationYValue);
        ObjectAnimator textPointMoveUp = ObjectAnimator.ofFloat(textPoint, "translationY", 0f, translationYValue);

        imageMoveUp.setDuration(1000); // 1 second
        textBloodMoveUp.setDuration(1000);
        textPointMoveUp.setDuration(1000);

        // Scale down the ImageView by 4dp
        ValueAnimator imageScaleDown = ValueAnimator.ofFloat(1f, 0.95f); // Scale down slightly
        imageScaleDown.setDuration(1000);
        imageScaleDown.addUpdateListener(animation -> {
            float scaleValue = (float) animation.getAnimatedValue();
            imageView.setScaleX(scaleValue);
            imageView.setScaleY(scaleValue);
        });

        // Shrink the TextView text size by 4dp
        ValueAnimator textSizeShrink = ValueAnimator.ofFloat(textBlood.getTextSize(), textBlood.getTextSize() - dpToPx(8));
        textSizeShrink.setDuration(1000);
        textSizeShrink.addUpdateListener(animation -> {
            float animatedValue = (float) animation.getAnimatedValue();
            textBlood.setTextSize(TypedValue.COMPLEX_UNIT_PX, animatedValue);
            textPoint.setTextSize(TypedValue.COMPLEX_UNIT_PX, animatedValue - dpToPx(8));  // For textPoint
        });


//        Fade IN Anmation

        AlphaAnimation fadeIn = new AlphaAnimation(0f, 1f); // From fully transparent to fully visible
        fadeIn.setDuration(1000); // Duration in milliseconds (1 second)
        fadeIn.setFillAfter(true); // Retain the end state after animation


        // Start animations
        login.startAnimation(fadeIn);
        register.startAnimation(fadeIn);
        imageMoveUp.start();
        textBloodMoveUp.start();
        textPointMoveUp.start();
        imageScaleDown.start();
        textSizeShrink.start();


        register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(getApplicationContext(),ProfileActivity.class);
                startActivity(i1);
            }
        });


        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i1=new Intent(getApplicationContext(),LoginActivity.class);
                startActivity(i1);
            }
        });




    }

    // Helper method to convert dp to pixels
    private float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }
}
