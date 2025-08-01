package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

public class MainActivity extends AppCompatActivity {

    TextInputEditText editTextName,editTextphone,editTextpassword,editTextconfirmpassword;
    Button btn;


    TextInputLayout emailTextInputLayout;
    TextInputEditText editTextB;




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        editTextName = findViewById(R.id.editTextA);
        editTextphone = findViewById(R.id.editTexte);
        editTextpassword = findViewById(R.id.editTextc);
        editTextconfirmpassword = findViewById(R.id.editTextd);
        emailTextInputLayout = findViewById(R.id.emailTextInputLayout);
        editTextB = findViewById(R.id.editTextB);
        btn = findViewById(R.id.button);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editTextName.getText().toString().trim();
                if(name.isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Enter Name", Toast.LENGTH_SHORT).show();
                    return;
                }else if(editTextphone.getText().toString().trim().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Enter Phone Number", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(editTextpassword.getText().toString().trim().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Enter Password", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(editTextconfirmpassword.getText().toString().trim().isEmpty()){
                    Toast.makeText(MainActivity.this, "Please Enter Confirm Password", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(!editTextpassword.getText().toString().trim().equals(editTextconfirmpassword.getText().toString().trim())){
                    Toast.makeText(MainActivity.this, "Password Not Match", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(!editTextB.getText().toString().trim().equals(emailTextInputLayout.getEditText().getText().toString().trim())){
                    Toast.makeText(MainActivity.this, "Email Not Match", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(editTextphone.getText().toString().trim().length()!=10){
                    Toast.makeText(MainActivity.this, "Please Enter Valid Phone Number", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(editTextpassword.getText().toString().trim().length()<8){
                    Toast.makeText(MainActivity.this, "Please Enter Valid Password", Toast.LENGTH_SHORT).show();
                    return;
                    }else if(editTextconfirmpassword.getText().toString().trim().length()<8){
                    Toast.makeText(MainActivity.this, "Please Enter Valid Confirm Password", Toast.LENGTH_SHORT).show();
                    return;
                }else {
                    Intent intent = new Intent(MainActivity.this, MainActivity2.class);
                    intent.putExtra("name", name);
                    intent.putExtra("email", editTextB.getText().toString().trim());
                    intent.putExtra("phone", editTextphone.getText().toString().trim());
                   // Toast.makeText(MainActivity.this, "Register Successfully", Toast.LENGTH_SHORT).show();
                    startActivity(intent);
                }
            }
        });
    }
}