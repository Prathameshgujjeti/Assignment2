package com.example.assignment2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.EmployeeViewHolder> {

    interface OnItemClickListener {
        void onItemClick(Employee employee);
    }

    ArrayList<Employee> employeeList;
    OnItemClickListener listener;

    public EmployeeAdapter(ArrayList<Employee> employeeList, OnItemClickListener listener) {
        this.employeeList = employeeList;
        this.listener = listener;
    }

    public static class EmployeeViewHolder extends RecyclerView.ViewHolder {
        TextView name, salary;

        public EmployeeViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.empName);
            salary = itemView.findViewById(R.id.empSalary);
        }

        public void bind(Employee employee, OnItemClickListener listener) {
            name.setText(employee.name);
            salary.setText("₹" + employee.salary);
            itemView.setOnClickListener(v -> listener.onItemClick(employee));
        }
    }

    @NonNull
    @Override
    public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item, parent, false);
        return new EmployeeViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
        holder.bind(employeeList.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }
}
