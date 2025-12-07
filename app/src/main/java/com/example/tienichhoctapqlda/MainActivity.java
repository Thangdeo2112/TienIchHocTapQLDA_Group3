package com.example.tienichhoctapqlda; // Đổi tên package theo project của bạn

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.example.tienichhoctapqlda.R;

public class MainActivity extends AppCompatActivity {

    // Khai báo biến
    private ImageButton btnClose;
    private CardView cardSyllabus, cardReminder, cardReview;
    private Button btnHome, btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Ánh xạ View (Binding)
        initViews();

        // 2. Thiết lập sự kiện (Events)
        setupEvents();
    }

    private void initViews() {
        btnClose = findViewById(R.id.btnClose);

        // Các thẻ chức năng chính
        cardSyllabus = findViewById(R.id.cardSyllabus);
        cardReminder = findViewById(R.id.cardReminder);
        cardReview = findViewById(R.id.cardReview);

        // Footer buttons
        btnHome = findViewById(R.id.btnHome);
        btnSettings = findViewById(R.id.btnSettings);
    }

    private void setupEvents() {
        // Sự kiện nút Đóng
        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showExitConfirmation();
            }
        });

        // Sự kiện vào Đề cương
        cardSyllabus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Code chuyển màn hình: Intent intent = new Intent(MainActivity.this, SyllabusActivity.class);
                // startActivity(intent);
                Toast.makeText(MainActivity.this, "Mở Đề cương bài giảng...", Toast.LENGTH_SHORT).show();
            }
        });

        // Sự kiện vào Nhắc hẹn
        cardReminder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Mở Quản lý nhắc hẹn...", Toast.LENGTH_SHORT).show();
            }
        });

        // Sự kiện vào Ôn tập
        cardReview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Mở Ôn tập kiểm tra...", Toast.LENGTH_SHORT).show();
            }
        });

        // Sự kiện Footer
        btnHome.setOnClickListener(v -> Toast.makeText(this, "Đang ở Trang chủ", Toast.LENGTH_SHORT).show());
        btnSettings.setOnClickListener(v -> Toast.makeText(this, "Vào Cài đặt", Toast.LENGTH_SHORT).show());
    }

    // Hộp thoại xác nhận thoát
    private void showExitConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận")
                .setMessage("Bạn có muốn đóng ứng dụng không?")
                .setPositiveButton("Có", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        finish(); // Đóng Activity
                        System.exit(0);
                    }
                })
                .setNegativeButton("Không", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }
}