package com.example.gra_w_kosci;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private Button rt;
    private Button res;
    private TextView wgry;
    private TextView wlos;
    private ImageView l1;
    private ImageView l2;
    private ImageView l3;
    private ImageView l4;
    private ImageView l5;
    private int sumaG = 0;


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
        rt = findViewById(R.id.rzut);
        res = findViewById(R.id.reset);
        wgry = findViewById(R.id.wynik_gry);
        wlos = findViewById(R.id.wynik_losu);
        l1 = findViewById(R.id.los1);
        l2 = findViewById(R.id.los2);
        l3 = findViewById(R.id.los3);
        l4 = findViewById(R.id.los4);
        l5 = findViewById(R.id.los5);
        ImageView[] zdj ={l1, l2, l3, l4, l5};

        rt.setOnClickListener(v ->{
            Random random = new Random();
            int[] kostki = {
                    R.drawable.k1,
                    R.drawable.k2,
                    R.drawable.k3,
                    R.drawable.k4,
                    R.drawable.k5,
                    R.drawable.k6
            };

            int[] wystapienia = new int[7];
            int suma = 0;

            for (int i = 0; i < zdj.length; i++) {
                int wylosowane = random.nextInt(6) + 1;
                zdj[i].setImageResource(kostki[wylosowane - 1]);
                wystapienia[wylosowane]++;
            }

            for (int i = 1; i <= 6; i++) {
                if (wystapienia[i] > 1) {
                    suma += i * wystapienia[i];
                }
            }
            sumaG = sumaG + suma;
            wlos.setText("Wynik tego losowania: " + suma);
            wgry.setText("Wynik gry: " + sumaG);
        });

        res.setOnClickListener(v -> {
            sumaG = 0;
            for(int i = 0; i < zdj.length; i++){
                zdj[i].setImageResource(R.drawable.question);
            }
            wlos.setText("Wynik tego losowania: 0");
            wgry.setText("Wynik gry: 0");
        });
    }
}