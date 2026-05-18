package com.example.taskflow;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

// Conexão com o FireBase
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class ViewsRecordsActivity extends AppCompatActivity {

    private TextView txtVisuaTitulo, txtVisuaData, txtVisuaDescricao;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_views_records);

        txtVisuaTitulo = findViewById(R.id.txtVisuaTitulo);
        txtVisuaData = findViewById(R.id.txtVisuaData);
        txtVisuaDescricao = findViewById(R.id.txtVisuaDescricao);

        db = FirebaseFirestore.getInstance();

        buscarRegistroDaNuvem();
    }

    private void buscarRegistroDaNuvem() {
        String usuarioEmail = getIntent().getStringExtra("USER_EMAIL");
        if (usuarioEmail == null) {
            usuarioEmail = "Sem e-mail";
        }

        final String emailBusca = usuarioEmail;

        db.collection("tarefas")
                .whereEqualTo("usuarioEmail", emailBusca)
                // REMOVEMOS o .limit(1) para trazer todos!
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && task.getResult() != null && !task.getResult().isEmpty()) {

                        // Criamos variáveis para acumular os textos de todos os registros
                        StringBuilder todosTitulos = new StringBuilder();
                        StringBuilder todasDescricoes = new StringBuilder();
                        StringBuilder todasDatas = new StringBuilder();

                        for (QueryDocumentSnapshot document : task.getResult()) {
                            String titulo = document.getString("titulo");
                            String descricao = document.getString("descricao");
                            String data = document.getString("data");

                            // Quebra de linha (\n) para separar um registro do outro
                            todosTitulos.append(titulo).append("\n\n");
                            todasDescricoes.append(descricao).append("\n\n");
                            todasDatas.append("📅 ").append(data).append("\n\n");
                        }

                        // Aplica o texto acumulado com todos os registros nas suas Views
                        txtVisuaTitulo.setText(todosTitulos.toString());
                        txtVisuaDescricao.setText(todasDescricoes.toString());
                        txtVisuaData.setText(todasDatas.toString());

                    } else {
                        Toast.makeText(ViewsRecordsActivity.this, "Nenhum registro encontrado para: " + emailBusca, Toast.LENGTH_SHORT).show();
                        txtVisuaTitulo.setText("Nenhum dado");
                        txtVisuaDescricao.setText("Crie um novo registro primeiro.");
                        txtVisuaData.setText("");
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(ViewsRecordsActivity.this, "Erro ao buscar dados: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}