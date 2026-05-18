package com.example.taskflow;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

// Conexão com o FireBase
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private EditText editTituloRegistro, editDescricaoRegistro;
    private Button btnSalvarRegistro;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        db = FirebaseFirestore.getInstance();

        editTituloRegistro = findViewById(R.id.editTituloRegistro);
        editDescricaoRegistro = findViewById(R.id.editDescricaoRegistro);
        btnSalvarRegistro = findViewById(R.id.btnSalvarRegistro);

        btnSalvarRegistro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String titulo = editTituloRegistro.getText().toString().trim();
                String descricao = editDescricaoRegistro.getText().toString().trim();

                if (titulo.isEmpty() || descricao.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                } else {
                    //Recupera o e-mail do usuário para etiquetar o registro na nuvem
                    String usuarioEmail = getIntent().getStringExtra("USER_EMAIL");
                    if (usuarioEmail == null) {
                        usuarioEmail = "usuario@email.com";
                    }

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
                    String dataAtual = sdf.format(new Date());

                    Map<String, Object> tarefa = new HashMap<>();
                    tarefa.put("titulo", titulo);
                    tarefa.put("descricao", descricao);
                    tarefa.put("data", dataAtual);
                    tarefa.put("usuarioEmail", usuarioEmail); // GRAVAÇÃO NA NUVEM CORRIGIDA

                    db.collection("tarefas")
                            .add(tarefa)
                            .addOnSuccessListener(documentReference -> {
                                Toast.makeText(RegisterActivity.this, "Salvo na Nuvem com sucesso!", Toast.LENGTH_SHORT).show();
                                finish();
                            })
                            .addOnFailureListener(e -> {
                                Toast.makeText(RegisterActivity.this, "Erro ao salvar na nuvem: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            });
                }
            }
        });
    }
}