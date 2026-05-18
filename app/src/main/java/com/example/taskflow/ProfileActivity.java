package com.example.taskflow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Importações do Firebase
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileActivity extends AppCompatActivity {

    private TextView txtEmailUsuario;
    private Button btnFazerNovoRegistro, btnVisualizarMeusRegistros;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Inicializa a autenticação do Firebase
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();

        // Vincula os componentes do XML com o Java
        txtEmailUsuario = findViewById(R.id.txtEmailUsuario);
        btnFazerNovoRegistro = findViewById(R.id.btnFazerRegistro);
        btnVisualizarMeusRegistros = findViewById(R.id.btnVisualizarRegistros);

        // 1. Tenta pegar primeiro o e-mail enviado via Intent pela tela de Login
        String emailLogado = getIntent().getStringExtra("USER_EMAIL");

        // 2. Se não veio nada pela Intent, tenta buscar direto da sessão do Firebase
        if (emailLogado == null && user != null && user.getEmail() != null) {
            emailLogado = user.getEmail();
        }

        // 3. Se ambos falharem, exibe uma mensagem de alerta clara para depuração
        if (emailLogado == null || emailLogado.isEmpty()) {
            emailLogado = "Sem sessão ativa";
        }

        // Aplica o e-mail correto no componente de texto da tela
        txtEmailUsuario.setText(emailLogado);

        final String emailParaPassar = emailLogado;

        // Clique para Fazer Novo Registro
        btnFazerNovoRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, RegisterActivity.class);
                intent.putExtra("USER_EMAIL", emailParaPassar);
                startActivity(intent);
            }
        });

        // Clique para Visualizar Meus Registros
        btnVisualizarMeusRegistros.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Abrindo a lista de registros salvos...", Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(ProfileActivity.this, ViewsRecordsActivity.class);
                intent.putExtra("USER_EMAIL", emailParaPassar);
                startActivity(intent);
            }
        });
    }
}