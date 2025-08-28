package br.pucpr.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class SegundaActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_segunda);
        Intent intent = getIntent();

        double resultado = intent.getDoubleExtra("resultado", 0.0);

        TextView txtResultado = findViewById(R.id.txtResultado);

        txtResultado.setText(String.valueOf("resultado:"+resultado));


    }
}