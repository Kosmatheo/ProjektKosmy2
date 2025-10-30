package com.example.kartkowiaczku2;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Button podpowiedz;
    private Button Lewo;
    private Button Prawo;
    private ImageView obraz;
    private ArrayList<Obrazy> Lista = new ArrayList<>();
    private int aktualnyObraz = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        podpowiedz = findViewById(R.id.podpowiedz);
        Lewo = findViewById(R.id.lewak);
        Prawo = findViewById(R.id.prawak);
        obraz = findViewById(R.id.obrazek);



        Lista.add(
                new Obrazy(
                        "On jest KOLOSEM " , R.drawable.bercik , false
                )
        );
        Lista.add(
                new Obrazy(
                        "To jest  Lara Tybur" , R.drawable.lara , false
                )
        );
        Lista.add(
                new Obrazy(
                        "To jest Pancernik " , R.drawable.reiner , false
                )
        );
        Lista.add(
                new Obrazy(
                        "To brat Erena Zeke " , R.drawable.zeke , false
                )
        );
        if(savedInstanceState != null){
            aktualnyObraz = savedInstanceState.getInt("aktualnyObraz");
            obraz.setImageResource(Lista.get(aktualnyObraz).getObraz());
        }

        podpowiedz.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Lista.get(aktualnyObraz).setCzyZnikniete(true);
                        podpowiedz.setVisibility(INVISIBLE);
                    }
                }
        );
        Prawo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(aktualnyObraz != 3) {
                            aktualnyObraz++;
                            if (Lista.get(aktualnyObraz).isCzyZnikniete()) {
                                podpowiedz.setVisibility(INVISIBLE);
                            } else {
                                podpowiedz.setVisibility(VISIBLE);
                            }
                            obraz.setImageResource(Lista.get(aktualnyObraz).getObraz());
                            podpowiedz.setText("" + Lista.get(aktualnyObraz).getPodpowiedz());
                        }
                    }
                }
        );
        Lewo.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(aktualnyObraz != 0) {
                            aktualnyObraz--;
                            if (Lista.get(aktualnyObraz).isCzyZnikniete()) {
                                podpowiedz.setVisibility(INVISIBLE);
                            } else {
                                podpowiedz.setVisibility(VISIBLE);
                            }
                            obraz.setImageResource(Lista.get(aktualnyObraz).getObraz());
                            podpowiedz.setText("" + Lista.get(aktualnyObraz).getPodpowiedz());
                        }
                    }
                }
        );
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("aktualnyObraz" , aktualnyObraz);
    }
}