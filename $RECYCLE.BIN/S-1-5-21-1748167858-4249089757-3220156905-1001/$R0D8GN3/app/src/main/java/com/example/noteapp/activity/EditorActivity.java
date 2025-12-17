package com.example.noteapp.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.noteapp.R;
import com.example.noteapp.database.DatabaseHelper;
import com.example.noteapp.model.Note;
import com.google.android.material.textfield.TextInputEditText;

public class EditorActivity extends AppCompatActivity {

    TextInputEditText edtTitle, edtContent;
    Button btnSave;
    Button btnExit;
    DatabaseHelper dbHelper;
    private Note currentNote = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editor);

        dbHelper = new DatabaseHelper(this);
        AddViews();
        AddEvents();
        CheckIntentData();
    }

    private void AddViews() {
        edtTitle = findViewById(R.id.edtEditorTitle);
        edtContent = findViewById(R.id.edtEditorContent);
        btnSave = findViewById(R.id.btnSave);
        btnExit = findViewById(R.id.btnExit);
    }

    private void AddEvents() {
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SaveNote();
            }
        });

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    //Hàm bật bàn phím
    private void showKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            // Yêu cầu bật bàn phím
            imm.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT);
        }
    }

    private void CheckIntentData() {
        if (getIntent().hasExtra("NOTE_TO_EDIT")) {
            // --- TRƯỜNG HỢP SỬA GHI CHÚ CŨ ---
            currentNote = (Note) getIntent().getSerializableExtra("NOTE_TO_EDIT");
            if (currentNote != null) {
                edtTitle.setText(currentNote.getTitle());
                edtContent.setText(currentNote.getContent());
                setTitle("Sửa Ghi Chú");

                // 3. Tự động focus vào ô Nội dung
                edtContent.requestFocus();
                // Di chuyển con trỏ đến cuối văn bản
                edtContent.setSelection(edtContent.getText().length());
                // Bật bàn phím
                showKeyboard(edtContent);
            }
        } else {
            //TRƯỜNG HỢP THÊM GHI CHÚ MỚI
            setTitle("Thêm Ghi Chú Mới");

            // Tự động focus vào ô Nội dung
            edtContent.requestFocus();
            //Bật bàn phím
            showKeyboard(edtContent);
        }
    }

    private void SaveNote() {
        String title = edtTitle.getText().toString().trim();
        String content = edtContent.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập tiêu đề", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentNote != null) {
            currentNote.setTitle(title);
            currentNote.setContent(content);
            dbHelper.updateNote(currentNote);
            Toast.makeText(this, "Đã cập nhật ghi chú", Toast.LENGTH_SHORT).show();
        } else {
            Note newNote = new Note();
            newNote.setTitle(title);
            newNote.setContent(content);
            dbHelper.addNote(newNote);
            Toast.makeText(this, "Đã lưu ghi chú mới", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}