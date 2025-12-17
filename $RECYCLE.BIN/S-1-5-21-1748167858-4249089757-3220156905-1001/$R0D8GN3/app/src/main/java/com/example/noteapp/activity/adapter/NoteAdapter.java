package com.example.noteapp.activity.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import com.example.noteapp.R;
import com.example.noteapp.activity.EditorActivity;
import com.example.noteapp.database.DatabaseHelper;
import com.example.noteapp.model.Note;
import java.util.ArrayList;
import java.util.Locale;

public class NoteAdapter extends RecyclerView.Adapter<NoteAdapter.NoteViewHolder> {

    private Context context;
    private ArrayList<Note> noteList;      // Danh sách đang hiển thị
    private ArrayList<Note> noteListFull;  // Danh sách gốc (phục vụ tìm kiếm)
    private DatabaseHelper dbHelper;

    //Constructor
    public NoteAdapter(Context context, ArrayList<Note> noteList, DatabaseHelper dbHelper) {
        this.context = context;
        this.noteList = noteList;
        this.dbHelper = dbHelper;
        // Tạo bản sao danh sách đầy đủ để tìm kiếm
        this.noteListFull = new ArrayList<>(noteList);
    }

    //Tạo View cho từng item
    @NonNull
    @Override
    public NoteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.dong_ghi_chu, parent, false);
        return new NoteViewHolder(view);
    }

    //Gán dữ liệu vào từng item
    @Override
    public void onBindViewHolder(@NonNull NoteViewHolder holder, int position) {
        Note note = noteList.get(position);

        holder.tvTitleRow.setText(note.getTitle());
        holder.tvContentRow.setText(note.getContent());

        //Sự kiện 1 Click (Sửa ghi chú)
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditorActivity.class);
            intent.putExtra("NOTE_TO_EDIT", note);
            context.startActivity(intent);
        });

        //Sự kiện 2 Nhấn giữ (Xóa ghi chú)
        holder.itemView.setOnLongClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Xóa Ghi Chú")
                    .setMessage("Bạn có chắc muốn xóa ghi chú này không?")
                    .setPositiveButton("Xóa", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                            int currentPosition = holder.getAdapterPosition();
                            if (currentPosition == RecyclerView.NO_POSITION) return;

                            Note noteToDelete = noteList.get(currentPosition);

                            // Xóa khỏi Database
                            dbHelper.deleteNote(noteToDelete);

                            // Xóa khỏi danh sách
                            noteList.remove(currentPosition);
                            noteListFull.remove(noteToDelete);

                            // Cập nhật RecyclerView
                            notifyItemRemoved(currentPosition);
                            notifyItemRangeChanged(currentPosition, noteList.size());

                            Toast.makeText(context, "Đã xóa ghi chú", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Hủy", null)
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .show();

            return true;
        });
    }

    //Trả về tổng số item
    @Override
    public int getItemCount() {
        return noteList.size();
    }

    //Hàm lọc (tìm kiếm)
    public void filter(String text) {
        String searchText = text.toLowerCase(Locale.getDefault());
        noteList.clear();

        if (searchText.isEmpty()) {
            noteList.addAll(noteListFull);
        } else {
            for (Note item : noteListFull) {
                if (item.getTitle().toLowerCase(Locale.getDefault()).contains(searchText) ||
                        item.getContent().toLowerCase(Locale.getDefault()).contains(searchText)) {
                    noteList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    //ViewHolder
    public static class NoteViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitleRow, tvContentRow;

        public NoteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitleRow = itemView.findViewById(R.id.tvTitleRow);
            tvContentRow = itemView.findViewById(R.id.tvContentRow);
        }
    }
}
