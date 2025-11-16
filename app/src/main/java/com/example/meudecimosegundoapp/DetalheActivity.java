package com.example.meudecimosegundoapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class DetalheActivity extends AppCompatActivity {

    // campos da Activity
    private Button btnVoltar;
    private TextView txtNome;
    private TextView txtDescricao;
    private ImageView imgDetalhe;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalhe); // inflar layout primeiro

        // inicializa views APÓS setContentView
        btnVoltar = findViewById(R.id.btnVoltar);
        // ATENÇÃO: use os mesmos ids que estão no seu activity_detalhe.xml
        // No seu XML anterior os ids eram: imgDetalhe, txtNomeDetalhe, txtDescDetalhe
        imgDetalhe = findViewById(R.id.imgDetalhe);
        txtNome = findViewById(R.id.txtNomeDetalhe);      // ajustei para txtNomeDetalhe
        txtDescricao = findViewById(R.id.txtDescDetalhe); // ajustei para txtDescDetalhe

        // recebe os dados enviados pela MainActivity (se existirem)
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nome = extras.getString("nome");
            String descricao = extras.getString("descricao");
            int imagemResId = extras.getInt("imagem", 0);

            if (nome != null) txtNome.setText(nome);
            if (descricao != null) txtDescricao.setText(descricao);
            if (imagemResId != 0) imgDetalhe.setImageResource(imagemResId);
        }

        // configura o botão voltar
        btnVoltar.setOnClickListener(v -> finish());
    }
}
