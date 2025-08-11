package com.example.assignment2;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class EmployeeDetailActivity extends AppCompatActivity {

    TextView name, age, salary;

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        name = findViewById(R.id.detailName);
        age = findViewById(R.id.detailAge);
        salary = findViewById(R.id.detailSalary);

        name.setText("Name: " + getIntent().getStringExtra("name"));
        age.setText("Age: " + getIntent().getIntExtra("age", 0));
        salary.setText("Salary: ₹" + getIntent().getIntExtra("salary", 0));
    }
}
