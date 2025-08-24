package com.example.socialsave;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Forgot_Password extends AppCompatActivity {

    private EditText etRecoveryInput;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.forgot_password);

        etRecoveryInput = findViewById(R.id.etRecoveryInput);
        Button btnRecoverPassword = findViewById(R.id.btnRecoverPassword);

        btnRecoverPassword.setOnClickListener(v -> {
            String recoveryInput = etRecoveryInput.getText().toString().trim();

            if (TextUtils.isEmpty(recoveryInput)) {
                Toast.makeText(this, "Please provide your Email or Phone Number", Toast.LENGTH_SHORT).show();
            } else {
                // Add recovery logic here (e.g., send password reset email or OTP)
                Toast.makeText(this, "Recovery instructions sent to " + recoveryInput, Toast.LENGTH_SHORT).show();
                finish();
            }
        });
    }
}


