import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TodoAdapter extends RecyclerView.Adapter<TodoAdapter.ViewHolder> {

    private ArrayList<String> todoList;

    public TodoAdapter(ArrayList<String> todoList) {
        this.todoList = todoList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_todo, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String todo = todoList.get(position);
        holder.tvTodo.setText(todo);

        // Xử lý khi nhấn giữ để xóa
        holder.itemView.setOnLongClickListener(v -> {
            showDeleteDialog(v.getContext(), position);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return todoList.size();
    }

    private void showDeleteDialog(Context context, int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle("Warning")
                .setMessage("Confirm delete?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    todoList.remove(position);
                    notifyItemRemoved(position);
                })
                .setNegativeButton("No", null)
                .show();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTodo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTodo = itemView.findViewById(R.id.tvTodo);
        }
    }
}
