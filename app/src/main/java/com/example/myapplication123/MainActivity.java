package com.example.myapplication123;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    String zwierze = "kot";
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

        ArrayList<String> zwierzeta = new ArrayList<>();
        zwierzeta.add("Kot");
        zwierzeta.add("Pies");
        zwierzeta.add("Świnka morska");
        ListView listView = findViewById(R.id.lista);
        ArrayAdapter<String> arrayAdapter =  new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, zwierzeta);
        listView.setAdapter(arrayAdapter);

        SeekBar slider =  findViewById(R.id.slider);
        TextView wiek = findViewById(R.id.wiek);
        EditText imie = findViewById(R.id.imie);
        Button guzik = findViewById(R.id.guzik);
        EditText cel = findViewById(R.id.cel);
        EditText czas = findViewById(R.id.czas);

        int[] wiekz = new int[]{18,20,9};
        listView.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        //Toast.makeText(MainActivity.this, "kliknieto wiek "+wiekz[i], Toast.LENGTH_LONG).show();
                        slider.setMax(wiekz[i]);
                        zwierze = zwierzeta.get(i);
                    }
                }
        );
        slider.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        wiek.setText(i+"");
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
        TextView wypisz = findViewById(R.id.wypisz);
        guzik.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        wypisz.setText(imie.getText()+", "+zwierze+", "+wiek.getText()+", "+cel.getText()+", "+czas.getText());
                    }
                }
        );
    }
}