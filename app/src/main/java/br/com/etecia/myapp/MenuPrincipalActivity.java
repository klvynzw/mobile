package br.com.etecia.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MenuPrincipalActivity extends AppCompatActivity {
    Button bSair;
    Button bCadastrar;
    Button bConsultar;
    Button bPerfil;
    Button bEstatistica;
    Button bAjuda;
    Button bSobre;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.menu_principal_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bCadastrar = findViewById(R.id.bCadastrar);
        bConsultar = findViewById(R.id.bConsultar);
        bPerfil = findViewById(R.id.bPerfil);
        bEstatistica = findViewById(R.id.bEstatistica);
        bAjuda = findViewById(R.id.bAjuda);
        bSobre = findViewById(R.id.bSobre);
        bSair = findViewById(R.id.bSair);
        bSair.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        bCadastrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), CadastroEstudoActivity.class));
                finish();
            }
        });
        bConsultar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), ConsultaEstudoActivity.class));
                finish();
            }
        });
        bPerfil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), PerfilEstudanteActivity.class));
                finish();
            }
        });
        bEstatistica.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), EstatisticasActivity.class));
                finish();
            }
        });
        bAjuda.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), AjudaActivity.class));
                finish();
            }
        });
        bSobre.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(getApplicationContext(), SobreActivity.class));
                finish();
            }
        });
    }
}