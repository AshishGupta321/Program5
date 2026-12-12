package com.example.program5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.content.Intent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Signin extends AppCompatActivity {

    EditText eusername, epwd;
    Button login;
    int count = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signin);

        eusername = findViewById(R.id.username);
        epwd = findViewById(R.id.password);
        login = findViewById(R.id.login);

        String regemail = getIntent().getStringExtra("email");
        String regpwd = getIntent().getStringExtra("userpwd");

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String newemail = eusername.getText().toString();
                String newpwd = epwd.getText().toString();

                if (regemail != null && regpwd != null
                        && regemail.equals(newemail)
                        && regpwd.equals(newpwd)) {

                    Toast.makeText(Signin.this, "Successful Login", Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(Signin.this, Welcome.class);
                    startActivity(intent);

                } else {

                    count++;

                    if (count == 2) {
                        Toast.makeText(Signin.this, "Failed Login Attempts", Toast.LENGTH_LONG).show();
                        login.setEnabled(false);
                    } else {
                        Toast.makeText(Signin.this, "Login Failed", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }
}