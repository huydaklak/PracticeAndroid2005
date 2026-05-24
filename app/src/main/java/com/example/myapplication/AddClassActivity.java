package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myapplication.database.DBConstant;
import com.example.myapplication.manager.ClassManager;
import com.example.myapplication.utils.AppConstant;

public class AddClassActivity extends AppCompatActivity {
    private EditText edClassCode;
    private EditText edClassName;
    private Button btnAddClass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_class);

        edClassCode = findViewById(R.id.edt_class_id);
        edClassName = findViewById(R.id.edt_class_name);
        btnAddClass = findViewById(R.id.btn_add_class);

        btnAddClass.setOnClickListener(v -> {
            String codeClass = edClassCode.getText().toString();
            String className = edClassName.getText().toString();

            if(codeClass.isEmpty()){
                edClassCode.setError("Vui lòng nhập mã lớp");
                edClassCode.requestFocus();
            }

            if(className.isEmpty()){
                Toast.makeText(this, "Nhập tên đầy đủ", Toast.LENGTH_SHORT).show();
                return;
            }

            ClassManager manager = new ClassManager(this);
            long result = manager.addClass(codeClass, className);

            if (result == 1){
                Toast.makeText(this, "Thêm không thành công", Toast.LENGTH_SHORT).show();

            }
            else {
                Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent();
                intent.putExtra(AppConstant.EXTRA_CLASS_CODE, codeClass);
                intent.putExtra(AppConstant.EXTRA_CLASS_NAME, className);

                setResult(RESULT_OK,intent);

                finish();
            }


        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}