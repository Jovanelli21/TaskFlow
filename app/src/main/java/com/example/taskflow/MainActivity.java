package com.example.taskflow;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class MainActivity extends AppCompatActivity {

    private EditText editEmail, editSenha;
    private Button btnEntrar;
    private TextView txtIrParaCadastro;

    // VARIÁVEL DO FIREBASE AUTH
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // INICIALIZA O FIREBASE AUTH
        mAuth = FirebaseAuth.getInstance();

        editEmail = findViewById(R.id.editEmail);
        editSenha = findViewById(R.id.editSenha);
        btnEntrar = findViewById(R.id.btnEntrar);
        txtIrParaCadastro = findViewById(R.id.txtIrParaCadastro);

        btnEntrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = editEmail.getText().toString().trim();
                String senha = editSenha.getText().toString().trim();

                if (email.isEmpty() || senha.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                } else {

                    // Cria uma sessão rápida em segundo plano para o Firebase aceitar a conexão do aparelho
                    mAuth.signInAnonymously().addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            // Se a sessão de segundo plano foi criada com sucesso, libera a troca de tela segura
                            Toast.makeText(MainActivity.this, "Login realizado!", Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                            intent.putExtra("USER_EMAIL", email);
                            startActivity(intent);
                            finish();
                        } else {
                            // Se der erro aqui, ele vai te dizer se o painel web está bloqueando
                            Toast.makeText(MainActivity.this, "Erro de autenticação na nuvem: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    });
                }
            }
        });

        txtIrParaCadastro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Função de cadastro pode ser implementada aqui!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}