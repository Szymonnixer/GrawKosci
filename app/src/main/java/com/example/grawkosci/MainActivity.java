package com.example.grawkosci;

import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView[] diceImages = new ImageView[5];
    private int gameScore = 0;
    private TextView rollResult;
    private TextView gameResult;
    private Button roll;
    private Button reset;
    private final int[] diceImageID = {
            R.drawable.k1, R.drawable.k2, R.drawable.k3,
            R.drawable.k4, R.drawable.k5, R.drawable.k6
    };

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

        diceImages[0] = findViewById(R.id.kosc1);
        diceImages[1] = findViewById(R.id.kosc2);
        diceImages[2] = findViewById(R.id.kosc3);
        diceImages[3] = findViewById(R.id.kosc4);
        diceImages[4] = findViewById(R.id.kosc5);
        rollResult = findViewById(R.id.txtRollResult);
        gameResult = findViewById(R.id.txtGameResult);
        roll = findViewById(R.id.btnRoll);
        reset = findViewById(R.id.btnRest);

        roll.setOnClickListener(view -> {
            Random random = new Random();
            int[] dice = new int[5];
            for(int i=0;i<5;i++){
                dice[i] = random.nextInt(6)+1;
                diceImages[i].setImageResource(diceImageID[dice[i] - 1]);
            }
            int points = countPoints(dice);
            rollResult.setText("Wynik tego losowania: "+points);
            gameScore += points;
            gameResult.setText("Wynik gry: "+gameScore);
        });

        reset.setOnClickListener(v -> {
            gameScore = 0;
            rollResult.setText("Wynik tego losowania: 0");
            gameResult.setText("Wynik gry: 0");

            for(int i = 0; i < diceImages.length; i++){
                diceImages[i].setImageResource(R.drawable.question);
            }
        });
    }

    private int countPoints(int[] dice){
        int points = 0;
        for(int i = 0; i < dice.length; i++){
            int repeat = 0;
            for(int j = 0; j < dice.length; j++){
                if(dice[j] == dice[i]){
                    repeat++;
                }
            }
            if(repeat >= 2){
                points += dice[i];
            }
        }
        return points;
    }
}