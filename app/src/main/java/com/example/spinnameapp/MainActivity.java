package com.example.spinnameapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText editText;
    private Button btn_sortear;
    private TextView text_resultado;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        editText = findViewById(R.id.edt_nomes);
        btn_sortear = findViewById(R.id.btn_sortear);
        text_resultado = findViewById(R.id.txt_resultado);

        btn_sortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nomes [] = editText.getText().toString().split(",");
                Random random = new Random();
                int index = random.nextInt(nomes.length);
                text_resultado.setText("Nome sorteado:"+nomes[index]);

            }
        });
    }
}