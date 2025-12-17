package com.example.ghichcngvic.activity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences; // THÊM: Cần thiết cho Shared Preferences
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText; // SỬA: Thay TextInputEditText (bị lỗi) bằng EditText
import android.widget.Toast;

// LOẠI BỎ CÁC IMPORTS GÂY LỖI:
// import androidx.activity.EdgeToEdge;
// import androidx.core.graphics.Insets;
// import androidx.core.view.ViewCompat;
// import androidx.core.view.WindowInsetsCompat;
// import com.google.android.material.textfield.TextInputEditText;
// import com.example.ghichcngvic.R; // R thường tự động nếu package đúng

import androidx.appcompat.app.AppCompatActivity;

import com.example.ghichcngvic.R;

public class MainActivity extends AppCompatActivity {
    //bước 1: Khai báo biến
    EditText edtTaiKhoan, edtMatKhau; // SỬA: Thay loại view từ TextInputEditText sang EditText
    CheckBox chkLuu;
    Button btnDangNhap;

    // THÊM: Khai báo SharedPreferences và Keys
    private SharedPreferences sharedPreferences;
    private final String PREF_NAME = "DangNhapData";
    private final String KEY_USERNAME = "username";
    private final String KEY_PASSWORD = "password";
    private final String KEY_REMEMBER = "rememberMe";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // LOẠI BỎ: EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //bước 3: gọi hàm
        AddViews();

        // THÊM: Khởi tạo SharedPreferences
        sharedPreferences = getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        // THÊM: Tải thông tin đã lưu
        loadLoginInfo();

        //bước 5: gọi hàm
        AddEvents();
    }

    //bước 2: Truy xuất các view
    private void AddViews()
    {
        // Tên biến giữ nguyên, ID khớp với XML
        edtTaiKhoan = findViewById(R.id.edtUsername);
        edtMatKhau = findViewById(R.id.edtPassword);
        chkLuu = findViewById(R.id.chkSave);
        btnDangNhap = findViewById(R.id.btnLogin);
    }

    //Bước 4: Viết hàm chứa các ự kiện
    private void AddEvents()
    {
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //lấy giá trị tài khoản và mật khẩu
                String taikhoan = edtTaiKhoan.getText().toString().trim();
                String matkhau = edtMatKhau.getText().toString().trim();
                boolean rememberMe = chkLuu.isChecked(); // Lấy trạng thái lưu

                if (taikhoan.equals("admin") && matkhau.equals("123")) {
                    Toast.makeText(MainActivity.this, "Đăng nhập thành công", Toast.LENGTH_SHORT).show();

                    // THÊM: LƯU thông tin vào SharedPreferences
                    saveLoginInfo(taikhoan, matkhau, rememberMe);

                    //hiển thị Activity hệ thống
                    Intent intent = new Intent(MainActivity.this, HethongActivity.class); // SỬA: Tên class là Hethong
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(MainActivity.this, "Tài khoản & mật khẩu chưa đúng", Toast.LENGTH_LONG).show();

                    // THÊM: Cập nhật trạng thái CheckBox ngay cả khi thất bại
                    saveLoginInfo(taikhoan, matkhau, rememberMe);
                }
            }
        });
    }

    // ------------------- HÀM MỚI CHO SHARED PREFERENCES -------------------

    private void loadLoginInfo() {
        boolean rememberMe = sharedPreferences.getBoolean(KEY_REMEMBER, false);
        chkLuu.setChecked(rememberMe);

        if (rememberMe) {
            String savedUsername = sharedPreferences.getString(KEY_USERNAME, "");
            String savedPassword = sharedPreferences.getString(KEY_PASSWORD, "");

            edtTaiKhoan.setText(savedUsername);
            edtMatKhau.setText(savedPassword);
        }
    }

    private void saveLoginInfo(String username, String password, boolean rememberMe) {
        SharedPreferences.Editor editor = sharedPreferences.edit();

        editor.putBoolean(KEY_REMEMBER, rememberMe);

        if (rememberMe) {
            editor.putString(KEY_USERNAME, username);
            editor.putString(KEY_PASSWORD, password);
        } else {
            editor.remove(KEY_USERNAME);
            editor.remove(KEY_PASSWORD);
        }

        editor.apply();
    }
    public class MainActivity extends AppCompatActivity {
    private void AddEvents()
    // Bước 6. Viết hàm Lưu thông tần xuống file
    private void SavePreferences()
    // Tạo dấi tượng get SharedPreferences
    SharedPreferences preferences = getSharedPreferences (preferences, NODE_PRIVATE):
    // Tao đấi tượng Editon để lưu thay đối
    SharedPreferences. Editor editor - preferences.edit();
    if(chkLuu.isChecked()==true){
            // Lus vão editor
            editor.putString( s: "putUser", edtTalKhoon.getText.toString());
            editor.putString( s: "putPass", edtMatkhau.getText().toString());
            editor.putBoolean( s: "putsave", chklvu, IsChecked());
        }
    else
        editor.clear); // xòa thông tần lưu trước co
    // Lưu xuống file editor. comit();
        //Bước 7
        protected void onPause(){
            super.onPause();
            SavePreferences();
        }
    }
    //Bước 8
prite void RestorPreferences(){
    SharedPreferences preferenes = getSharedPreferences(preferName,MODE_PRIVATE)};
    boolean luuThongTin = sharedPreferences.getBoolean( s: "putSave", b: false );
    {
        String taiKhoan = preferenes.getString( s: "putUser", s1: "");
        String matKhau = preferenes.getString( s: "putPass", s1: "");
        edtTaiKhoan.setText(taiKhoan);
        edtMatKhau.setText(matKhau);
    }
    chkLuu.setChecked(LuuThongTin);
}
//Buoc 9
protected void onResume(){
    super. onResume();
    RestorPreferenes();
}

