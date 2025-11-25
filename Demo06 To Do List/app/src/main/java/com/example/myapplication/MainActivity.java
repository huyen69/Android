//package com.example.todolist;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private EditText editInput;
    private Button btnAdd;
    private ListView lvTodo;
    private ArrayList<String> todoList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Liên kết giao diện
        editInput = findViewById(R.id.edit_input);
        btnAdd = findViewById(R.id.btn);
        lvTodo = findViewById(R.id.tvtodo);

        // Tạo danh sách và adapter
        todoList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, todoList);
        lvTodo.setAdapter(adapter);

        // Xử lý sự kiện khi nhấn nút "ADD"
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String task = editInput.getText().toString().trim();
                if (!task.isEmpty()) {
                    todoList.add(task); // Thêm task vào danh sách
                    adapter.notifyDataSetChanged(); // Cập nhật giao diện ListView
                    editInput.setText(""); // Xóa nội dung EditText
                }
            }
        });

        // Xử lý khi nhấn giữ vào một mục để xóa
        lvTodo.setOnItemLongClickListener((parent, view, position, id) -> {
            todoList.remove(position); // Xóa mục tại vị trí được chọn
            adapter.notifyDataSetChanged(); // Cập nhật giao diện
            return true;
        });
    }
}
