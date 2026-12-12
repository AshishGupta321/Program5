package com.example.program5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Signup extends AppCompatActivity {

    EditText username, pwd;
    Button signup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        username = findViewById(R.id.username);
        pwd = findViewById(R.id.password);
        signup = findViewById(R.id.signup);

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String email = username.getText().toString().trim();
                String userpwd = pwd.getText().toString();

                if (email.isEmpty()) {
                    Toast.makeText(Signup.this, "Enter Username", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (userpwd.length() < 8) {
                    Toast.makeText(Signup.this, "Password must have at least 8 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                boolean lower = false, upper = false, digit = false, special = false;

                for (int i = 0; i < userpwd.length(); i++) {
                    char ch = userpwd.charAt(i);

                    if (Character.isLowerCase(ch)) lower = true;
                    else if (Character.isUpperCase(ch)) upper = true;
                    else if (Character.isDigit(ch)) digit = true;
                    else special = true;
                }

                if (!lower || !upper || !digit || !special) {
                    Toast.makeText(Signup.this,
                            "Use uppercase, lowercase, number and special character",
                            Toast.LENGTH_LONG).show();
                    return;
                }

                Toast.makeText(Signup.this, "Signup Successful", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(Signup.this, Signin.class);
                intent.putExtra("email", email);
                intent.putExtra("userpwd", userpwd);
                startActivity(intent);
            }
        });
    }
}