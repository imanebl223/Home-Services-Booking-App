package com.example.servicesapp.ui.reservations;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.servicesapp.R;
import com.example.servicesapp.data.model.Employee;

import java.util.List;

public class EmployeesAdapter extends ListAdapter<Employee, EmployeesAdapter.EmployeeViewHolder> {
    
    private final OnEmployeeClickListener onEmployeeClickListener;
    
    public interface OnEmployeeClickListener {
        void onEmployeeClick(Employee employee);
    }
    
    public EmployeesAdapter(OnEmployeeClickListener onEmployeeClickListener) {
        super(new EmployeeDiffCallback());
        this.onEmployeeClickListener = onEmployeeClickListener;
    }
    
    @NonNull
    @Override
    public EmployeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_employee, parent, false);
        return new EmployeeViewHolder(view, onEmployeeClickListener);
    }
    
    @Override
    public void onBindViewHolder(@NonNull EmployeeViewHolder holder, int position) {
        holder.bind(getItem(position));
    }
    
    public void submitList(List<Employee> employees) {
        super.submitList(employees);
    }
    
    static class EmployeeViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvEmployeeName;
        private final TextView tvEmployeePhone;
        private final TextView tvEmployeeService;
        private final OnEmployeeClickListener onEmployeeClickListener;
        
        public EmployeeViewHolder(@NonNull View itemView, OnEmployeeClickListener onEmployeeClickListener) {
            super(itemView);
            this.onEmployeeClickListener = onEmployeeClickListener;
            tvEmployeeName = itemView.findViewById(R.id.tvEmployeeName);
            tvEmployeePhone = itemView.findViewById(R.id.tvEmployeePhone);
            tvEmployeeService = itemView.findViewById(R.id.tvEmployeeService);
        }
        
        public void bind(Employee employee) {
            tvEmployeeName.setText(employee.getName());
            tvEmployeePhone.setText("Phone: " + employee.getPhoneNumber());
            
            String serviceName = employee.getService() != null ? employee.getService().getName() : "No service assigned";
            tvEmployeeService.setText("Service: " + serviceName);
            
            itemView.setOnClickListener(v -> {
                if (onEmployeeClickListener != null) {
                    onEmployeeClickListener.onEmployeeClick(employee);
                }
            });
        }
    }
    
    private static class EmployeeDiffCallback extends DiffUtil.ItemCallback<Employee> {
        @Override
        public boolean areItemsTheSame(@NonNull Employee oldItem, @NonNull Employee newItem) {
            return oldItem.getId().equals(newItem.getId());
        }
        
        @Override
        public boolean areContentsTheSame(@NonNull Employee oldItem, @NonNull Employee newItem) {
            return oldItem.getName().equals(newItem.getName()) &&
                    oldItem.getPhoneNumber().equals(newItem.getPhoneNumber());
        }
    }
} 