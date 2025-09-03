package com.example.lampada;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends AppCompatActivity {

    private TextView tvMensagem;
    private Button btnLigar;
    private Button btnDesligar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvMensagem = findViewById(R.id.tvMensagem);
        btnLigar = findViewById(R.id.btnLigar);
        btnDesligar = findViewById(R.id.btnDesligar);

        btnLigar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMensagem.setText("Lâmpada Ligada");
                enviarRequest("https://aldriano.com.br/lampada/api/?flag=1");
            }
        });

        btnDesligar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvMensagem.setText("Lâmpada Desligada");
                enviarRequest("https://aldriano.com.br/lampada/api/?flag=0");
            }
        });
    }

    private void enviarRequest(String urlString) {
        // Cria uma thread separada para não travar a UI
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    URL url = new URL(urlString);
                    HttpURLConnection conexao = (HttpURLConnection) url.openConnection();
                    conexao.setRequestMethod("GET");

                    BufferedReader in = new BufferedReader(new InputStreamReader(conexao.getInputStream()));
                    String inputLine;
                    StringBuilder resposta = new StringBuilder();

                    while ((inputLine = in.readLine()) != null) {
                        resposta.append(inputLine);
                    }
                    in.close();

                    // Apenas loga a resposta no console (Logcat)
                    System.out.println("Resposta da API: " + resposta.toString());

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }
}