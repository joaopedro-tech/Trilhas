package com.example.projetotrilhas;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class Tela03 extends AppCompatActivity implements View.OnClickListener{
    private ImageView img1, img2, img3, img4, img5, img6, img7, img8, imgPrimeiroToque, imgSegundoToque;
    private Button btnRestart, btnFinish;
    private int imagemPrimeiroToque, imagemSegundoToque, contaToque, paresAcertados;
    private TextView texto, contador;
    private ArrayList<Integer> lista;
    private boolean esperando = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela03);

        texto = findViewById(R.id.textView3);
        Intent i = new Intent();
        i = getIntent();
        if(i != null){
            // Significa que não veio corrompido
            Bundle caixa = new Bundle();
            caixa = i.getExtras();
            if(caixa != null){
                // Significa que a caixa não veio corrompida
                String x = caixa.getString("nome");
                texto.setText(x);
            }
        }
        paresAcertados = 0;
        lista = new ArrayList<Integer>();
        lista.add(R.drawable.ic_action_name_5);
        lista.add(R.drawable.ic_action_name_5);
        lista.add(R.drawable.ic_action_name_6);
        lista.add(R.drawable.ic_action_name_6);
        lista.add(R.drawable.ic_action_name_7);
        lista.add(R.drawable.ic_action_name_7);
        lista.add(R.drawable.ic_action_name_8);
        lista.add(R.drawable.ic_action_name_8);
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                contador.setText("3");
            }
        }, 1000);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                contador.setText("2");
            }
        }, 2000);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                contador.setText("1");
            }
        }, 3000);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                contador.setText("Já!");
                // Oculta imagens E habilita
                img1.setImageResource(R.drawable.ic_action_name);
                img3.setImageResource(R.drawable.ic_action_name);
                img2.setImageResource(R.drawable.ic_action_name);
                img5.setImageResource(R.drawable.ic_action_name);
                img4.setImageResource(R.drawable.ic_action_name);
                img6.setImageResource(R.drawable.ic_action_name);
                img7.setImageResource(R.drawable.ic_action_name);
                img8.setImageResource(R.drawable.ic_action_name);
                img1.setEnabled(true);
                img2.setEnabled(true);
                img3.setEnabled(true);
                img4.setEnabled(true);
                img5.setEnabled(true);
                img6.setEnabled(true);
                img7.setEnabled(true);
                img8.setEnabled(true);
                // Esconde contador após 1000ms
                new Handler().postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        contador.setVisibility(View.GONE);
                    }
                }, 1000);
            }
        }, 4000);
        imgPrimeiroToque = new ImageView(this);
        imgSegundoToque = new ImageView(this);
        contaToque = 0;
    }

    public void compara(int imagem1, int imagem2){
        contaToque = 0;
        esperando = true;  // Marca como esperando
        if(imagem1 == imagem2){
            imgPrimeiroToque.setEnabled(false);
            imgPrimeiroToque.setBackgroundColor(Color.GREEN);
            imgSegundoToque.setEnabled(false);
            imgSegundoToque.setBackgroundColor(Color.GREEN);
            esperando = false;  // Acertou, libera logo
            paresAcertados++;
        }else if(paresAcertados == 4){
            contador.setText("Vitória!");

        }else{
            imgPrimeiroToque.setBackgroundColor(Color.RED);
            imgSegundoToque.setBackgroundColor(Color.RED);
            // Desabilita TODAS as cartas durante o delay
            img1.setEnabled(false);
            img2.setEnabled(false);
            img3.setEnabled(false);
            img4.setEnabled(false);
            img5.setEnabled(false);
            img6.setEnabled(false);
            img7.setEnabled(false);
            img8.setEnabled(false);

            Handler h = new Handler();
            h.postDelayed(new Runnable() {
                @Override
                public void run() {
                    imgPrimeiroToque.setImageResource(R.drawable.ic_action_name);
                    imgSegundoToque.setImageResource(R.drawable.ic_action_name);
                    imgPrimeiroToque.setBackgroundColor(Color.alpha(16777215));
                    imgSegundoToque.setBackgroundColor(Color.alpha(16777215));
                    // Reabilita TODAS as cartas
                    img1.setEnabled(true);
                    img2.setEnabled(true);
                    img3.setEnabled(true);
                    img4.setEnabled(true);
                    img5.setEnabled(true);
                    img6.setEnabled(true);
                    img7.setEnabled(true);
                    img8.setEnabled(true);
                    esperando = false;  // Libera para novo turno
                }
            }, 3000);
        }
    }

    private void carregaTudo(){
        img1 = findViewById(R.id.imageView1);
        img2 = findViewById(R.id.imageView2);
        img3 = findViewById(R.id.imageView3);
        img4 = findViewById(R.id.imageView4);
        img5 = findViewById(R.id.imageView5);
        img6 = findViewById(R.id.imageView6);
        img7 = findViewById(R.id.imageView7);
        img8 = findViewById(R.id.imageView8);
        contador = findViewById(R.id.contador);
        btnFinish = findViewById(R.id.btnFinish);
        btnRestart = findViewById(R.id.btnRestart);
        img1.setOnClickListener(this);
        img2.setOnClickListener(this);
        img3.setOnClickListener(this);
        img4.setOnClickListener(this);
        img5.setOnClickListener(this);
        img6.setOnClickListener(this);
        img7.setOnClickListener(this);
        img8.setOnClickListener(this);
        img1.setEnabled(false);
        img2.setEnabled(false);
        img3.setEnabled(false);
        img4.setEnabled(false);
        img5.setEnabled(false);
        img6.setEnabled(false);
        img7.setEnabled(false);
        img8.setEnabled(false);
        Collections.shuffle(lista);
        img1.setImageResource(lista.get(0));
        img2.setImageResource(lista.get(1));
        img3.setImageResource(lista.get(2));
        img4.setImageResource(lista.get(3));
        img5.setImageResource(lista.get(4));
        img6.setImageResource(lista.get(5));
        img7.setImageResource(lista.get(6));
        img8.setImageResource(lista.get(7));
    }
    @Override
    public void onClick(View v) {
        if(esperando) return;
        contaToque++;

        if(v == img1){
            img1.setImageResource(lista.get(0));
            if(contaToque == 1){
                imgPrimeiroToque = img1;
                imagemPrimeiroToque = lista.get(0);
            }else{
                imgSegundoToque = img1;
                imagemSegundoToque = lista.get(0);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img2){
            img2.setImageResource(lista.get(1));
            if(contaToque == 1){
                imgPrimeiroToque = img2;
                imagemPrimeiroToque = lista.get(1);
            }else{
                imgSegundoToque = img2;
                imagemSegundoToque = lista.get(1);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img3){
            img3.setImageResource(lista.get(2));
            if(contaToque == 1){
                imgPrimeiroToque = img3;
                imagemPrimeiroToque = lista.get(2);
            }else{
                imgSegundoToque = img3;
                imagemSegundoToque = lista.get(2);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img4){
            img4.setImageResource(lista.get(3));
            if(contaToque == 1){
                imgPrimeiroToque = img4;
                imagemPrimeiroToque = lista.get(3);
            }else{
                imgSegundoToque = img4;
                imagemSegundoToque = lista.get(3);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img5){
            img5.setImageResource(lista.get(4));
            if(contaToque == 1){
                imgPrimeiroToque = img5;
                imagemPrimeiroToque = lista.get(4);
            }else{
                imgSegundoToque = img5;
                imagemSegundoToque = lista.get(4);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img6){
            img6.setImageResource(lista.get(5));
            if(contaToque == 1){
                imgPrimeiroToque = img6;
                imagemPrimeiroToque = lista.get(5);
            }else{
                imgSegundoToque = img6;
                imagemSegundoToque = lista.get(5);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img7){
            img7.setImageResource(lista.get(6));
            if(contaToque == 1){
                imgPrimeiroToque = img7;
                imagemPrimeiroToque = lista.get(6);
            }else{
                imgSegundoToque = img7;
                imagemSegundoToque = lista.get(6);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(v == img8){
            img8.setImageResource(lista.get(7));
            if(contaToque == 1){
                imgPrimeiroToque = img8;
                imagemPrimeiroToque = lista.get(7);
            }else{
                imgSegundoToque = img8;
                imagemSegundoToque = lista.get(7);
                compara(imagemPrimeiroToque, imagemSegundoToque);
            }
        }
        if(paresAcertados == 4){
            if(v == btnRestart){
                carregaTudo();
            }
        }
    }
}