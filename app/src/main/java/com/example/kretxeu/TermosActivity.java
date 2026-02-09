package com.example.kretxeu;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;

import androidx.appcompat.app.AppCompatActivity;

public class TermosActivity extends AppCompatActivity {

    CheckBox cbAceitarTermos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_termos);

        cbAceitarTermos = findViewById(R.id.cbAceitarTermos);

        cbAceitarTermos.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Intent data = new Intent();
                data.putExtra("TERMO_ACEITO", true);
                setResult(RESULT_OK, data);
                finish(); // volta automaticamente
            }
        });
    }
}
