package com.example.cos;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private ArrayList<pytanie> pytaniesLista;
    private RadioGroup radioGroup;
    private RadioButton radioButton1, radioButton2, radioButton3, radioButton4;
    private RadioButton[] radioButtons;
    private TextView textView;
    private Button button;
    private int aktualnepyt;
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
        radioGroup = findViewById(R.id.radioGroup);
        radioButton1 = findViewById(R.id.radioButton);
        radioButton2 = findViewById(R.id.radioButton);
        radioButton3 = findViewById(R.id.radioButton);
        radioButton4 = findViewById(R.id.radioButton);
        textView = findViewById(R.id.button);
        radioButtons = new RadioButton[]{
                radioButton1, radioButton2, radioButton3, radioButton4
        };
        button = findViewById(R.id.button);
        utwpyt();
        wypelnijWidokPytania(0);
        button.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        if(aktualnepyt<pytaniesLista.size()-1) {
                            aktualnepyt++;
                            wypelnijWidokPytania(aktualnepyt);
                        }
                    }
                }
        );
    }
        private void wypelnijWidokPytania(int ktorePytanie) {
            pytanie aktualnepyt = pytaniesLista.get(ktorePytanie);
            textView.setText(aktualnepyt.getTrescPytania());
            for (int i = 0; i<radioButtons.length; i++){
                radioButtons[i].setText(aktualnepyt.getOdpowiedzi()[i]);
            }
        }
        private void utwpyt(){
            pytaniesLista = new ArrayList<>();
            pytaniesLista.add( new pytanie("kto robi najwiekszą patologie w tej klasie ", "trela",
                    "Nowacki", "Cymer", "Nikt", 3));
            pytaniesLista.add( new pytanie("kto nie przychodzi caly czas na lekcje ", "trela",
                    "rasztabiga", "Cymer", "nowacki", 0));
            pytaniesLista.add( new pytanie("kto jest najlepszym graczem sapera ", "trela",
                    "kozacki", "Cymer", "nowacki", 1));

    }


}