package com.example.noteapp.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.noteapp.R;
import com.example.noteapp.activity.adapter.NoteAdapter;
import com.example.noteapp.database.DatabaseHelper;
import com.example.noteapp.model.Note;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

public class HeThongActivity extends AppCompatActivity {

    RecyclerView rvNotes;

    FloatingActionButton fabAddNote;
    DatabaseHelper dbHelper;
    NoteAdapter noteAdapter;
    ArrayList<Note> noteList;

    ImageButton btnToggleTheme;
    SharedPreferences sharedPreferences;
    boolean isDarkModeOn;

    EditText edtTimKiem;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        isDarkModeOn = sharedPreferences.getBoolean("isDarkModeOn", false);
        if (isDarkModeOn) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hethong);

        dbHelper = new DatabaseHelper(this);

        rvNotes = findViewById(R.id.rvNotes);
        fabAddNote = findViewById(R.id.fabAddNote);
        edtTimKiem = findViewById(R.id.edtTimKiem);
        btnToggleTheme = findViewById(R.id.btnToggleTheme);

        rvNotes.setLayoutManager(new LinearLayoutManager(this));

        loadNotes();

        //Sự kiện nút Thêm
        fabAddNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HeThongActivity.this, EditorActivity.class);
                startActivity(intent);
            }
        });

        //Sự kiện nút Đổi Sáng/Tối
        btnToggleTheme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sharedPreferences.edit();
                if (isDarkModeOn) {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                    editor.putBoolean("isDarkModeOn", false);
                } else {
                    AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                    editor.putBoolean("isDarkModeOn", true);
                }
                editor.apply();
            }
        });

        //SỰ KIỆN TÌM KIẾM
        edtTimKiem.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Khi gõ, gọi hàm filter của adapter
                if (noteAdapter != null) {
                    noteAdapter.filter(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadNotes();
        edtTimKiem.setText("");
    }
    private void loadNotes() {
        // Tải danh sách từ CSDL
        noteList = dbHelper.getAllNotes();
        // Tạo Adapter mới
        noteAdapter = new NoteAdapter(this, noteList, dbHelper);
        // Gán Adapter cho RecyclerView
        rvNotes.setAdapter(noteAdapter);
    }
}