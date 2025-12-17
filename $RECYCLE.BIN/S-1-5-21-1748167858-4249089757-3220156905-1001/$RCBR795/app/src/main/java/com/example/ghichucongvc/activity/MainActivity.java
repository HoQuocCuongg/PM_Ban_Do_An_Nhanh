package com.example.ghichucongvc.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ghichucongvc.R;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {
    // Bước 1: Khai báo biến
    TextInputEditText edtTaiKhoan, edtMatKhau;
    CheckBox chkLuu;
    Button btnDangNhap;
    // Khai báo và khởi tạo tên tập tin lưu trạng thái
    String preferName = "DangNhapData";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Bước 3: gọi hàm
        AddViews();

        // Bước 5: gọi hàm
        AddEvents();
    }

    // bước 2: Truy xuất các view
    private void AddViews() {
        edtTaiKhoan = findViewById(R.id.editTextTaiKhoan);
        edtMatKhau = findViewById(R.id.editTextMatKhau);
        chkLuu = findViewById(R.id.checkBoxLuu);
        btnDangNhap = findViewById(R.id.btnDangNhap);
    }

    // Bước 4: Viết hàm chứa các sự kiện
    private void AddEvents() {
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // lấy giá trị tài khoản và mật khẩu
                String taikhoan = edtTaiKhoan.getText().toString().trim();
                String matkhau = edtMatKhau.getText().toString().trim();

                if (taikhoan.equals("admin") && matkhau.equals("123")) {
                    Toast.makeText(MainActivity.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();

                    // Gọi hàm lưu thông tin đăng nhập
                    SavePreferences();

                    // hiển thị Activity hệ thống
                    Intent intent = new Intent(MainActivity.this, HeTHongActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Tài khoản & mật khẩu chưa đúng", Toast.LENGTH_LONG).show();
                }
            }
        });
    }
    // Bước 6: Viết hàm lưu thông tin xuống file (SharedPreferences)
    private void SavePreferences() {
        // Tạo đối tượng SharedPreferences
        SharedPreferences preferences = getSharedPreferences(preferName, MODE_PRIVATE);

        // Tạo đối tượng Editor để lưu thay đổi
        SharedPreferences.Editor editor = preferences.edit();

        if (chkLuu.isChecked() == true) {
            // Lưu vào editor
            editor.putString("putUser", edtTaiKhoan.getText().toString());
            editor.putString("putPass", edtMatKhau.getText().toString());
            editor.putBoolean("putSave", chkLuu.isChecked());
        } else {
            // Xóa thông tin lưu trước đó
            editor.clear();
        }
        // Lưu xuống file
        editor.commit();
    }
    //Bước 7: Gọi hàm onPause để lưu thông tin
    @Override
    protected void onPause() {
        super.onPause();
        SavePreferences();
    }
    // Bước 8. Viết hàm đọc dữ liệu trong file Preference
    private void RestorePreference() {
        SharedPreferences preferences = getSharedPreferences(preferName, MODE_PRIVATE);

        // Lấy giá trị putSave, nếu không tìm thấy thì cho giá trị mặc định là false
        // (không check vào CheckBox)
        boolean luuThongTin = preferences.getBoolean("putSave", false);
        if (luuThongTin == true) { // Nếu lưu thông tin là true
            String taiKhoan = preferences.getString("putUser", "");
            String matKhau = preferences.getString("putPass", "");
            edtTaiKhoan.setText(taiKhoan);
            edtMatKhau.setText(matKhau);
        }
        chkLuu.setChecked(luuThongTin);
    }
    // Bước 9. Gọi hàm onResume để đọc thông tin trong file Preference
    @Override
    protected void onResume() {
        super.onResume();
        RestorePreference();
    }
}
