package com.example.assignment2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Employee> employeeList;
    EmployeeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.recyclerView);
        employeeList = new ArrayList<>();

        loadEmployeeData();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new EmployeeAdapter(employeeList, employee -> {
            Intent intent = new Intent(MainActivity.this, EmployeeDetailActivity.class);
            intent.putExtra("name", employee.name);
            intent.putExtra("age", employee.age);
            intent.putExtra("salary", employee.salary);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);
    }

    private void loadEmployeeData() {
        try {
            InputStream is = getAssets().open("EmployeeDetails.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, StandardCharsets.UTF_8);

            JSONObject obj = new JSONObject(json);
            JSONArray arr = obj.getJSONArray("employees");

            for (int i = 0; i < arr.length(); i++) {
                JSONObject e = arr.getJSONObject(i);
                employeeList.add(new Employee(e.getString("name"), e.getInt("age"), e.getInt("salary")));
            }

        } catch (Exception e) {
            Toast.makeText(this, "Error loading JSON", Toast.LENGTH_SHORT).show();
        }
    }
}
