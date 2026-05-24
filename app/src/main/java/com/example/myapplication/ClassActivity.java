package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapter.ClassAdapter;
import com.example.myapplication.model.ClassModel;
import com.example.myapplication.utils.AppConstant;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ClassActivity extends AppCompatActivity {
    private ImageButton btnBack;
    private FloatingActionButton fltAdd;
    private RecyclerView rcvClass;
    private List<ClassModel> classModelList;
    private ClassAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_class);

        btnBack = findViewById(R.id.btn_back_add_class);
        rcvClass = findViewById(R.id.rcv_class);
        fltAdd = findViewById(R.id.fltAdd);

        classModelList = new ArrayList<>();
        adapter = new ClassAdapter(classModelList);
        rcvClass.setAdapter(adapter);
        rcvClass.setLayoutManager(new LinearLayoutManager(this));

        ActivityResultLauncher<Intent> launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result ->{
                    if (result.getResultCode() == RESULT_OK){
                        Intent data = result.getData();
                        if (data != null){
                            String classCode = data.getStringExtra(AppConstant.EXTRA_CLASS_CODE);
                            String className = data.getStringExtra(AppConstant.EXTRA_CLASS_NAME);

                            ClassModel model = new ClassModel();
                            model.setCode(classCode);
                            model.setName(className);
                            classModelList.add(model);
                            adapter.notifyDataSetChanged();
                        }
                    }
                }
        );
        fltAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddClassActivity.class);
            launcher.launch(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}