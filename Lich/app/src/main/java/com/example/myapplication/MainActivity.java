package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Task> todoList; // Danh sách các công việc
    private ArrayAdapter<Task> adapter; // Adapter để liên kết danh sách với ListView
    private ListView listView; // Danh sách hiển thị công việc

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Khởi tạo danh sách công việc
        todoList = new ArrayList<>();
        todoList.add(new Task("Task 1: Do something", "2025-01-01", "2025-01-02"));
        todoList.add(new Task("Task 2: Another task", "2025-01-03", "2025-01-04"));
        todoList.add(new Task("Task 3: More tasks", "2025-01-05", "2025-01-06"));

        // 2. Tìm ListView và liên kết adapter
        listView = findViewById(R.id.listView);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, todoList);
        listView.setAdapter(adapter);

        // 3. Thêm chức năng cho FAB
        FloatingActionButton fab = findViewById(R.id.fab);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showAddTaskDialog();
            }
        });

        // 4. Thêm chức năng xóa khi nhấn giữ vào mục trong danh sách
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Task task = todoList.get(position); // Lấy Task từ danh sách
            showDeleteTaskDialog(task, position);
            return true;
        });
    }

    // Hiển thị hộp thoại để thêm công việc mới
    private void showAddTaskDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add New Task");

        // Inflate custom layout
        final View customLayout = getLayoutInflater().inflate(R.layout.dialog_add_task, null);
        builder.setView(customLayout);

        // Tạo dialog
        AlertDialog dialog = builder.create();

        // Lấy EditText và Button từ layout
        EditText inputTask = customLayout.findViewById(R.id.taskInput);
        EditText startDateInput = customLayout.findViewById(R.id.startDateInput);
        EditText endDateInput = customLayout.findViewById(R.id.endDateInput);
        Button addTaskButton = customLayout.findViewById(R.id.addTaskButton);

        // Xử lý sự kiện nút Add Task
        addTaskButton.setOnClickListener(v -> {
            String name = inputTask.getText().toString().trim();
            String startDate = startDateInput.getText().toString().trim();
            String endDate = endDateInput.getText().toString().trim();

            if (!name.isEmpty() && !startDate.isEmpty() && !endDate.isEmpty()) {
                Task newTask = new Task(name, startDate, endDate); // Tạo task mới
                todoList.add(newTask); // Thêm vào danh sách
                adapter.notifyDataSetChanged(); // Cập nhật ListView
                Toast.makeText(this, "Task added", Toast.LENGTH_SHORT).show();
                dialog.dismiss(); // Đóng dialog
            } else {
                Toast.makeText(this, "All fields must be filled", Toast.LENGTH_SHORT).show();
            }
        });

        // Hiển thị dialog
        dialog.show();
    }

    // Hiển thị hộp thoại xác nhận xóa công việc
    private void showDeleteTaskDialog(Task task, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Delete Task")
                .setMessage("Are you sure you want to delete this task: " + task.toString() + "?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    todoList.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                .create()
                .show();
    }
}