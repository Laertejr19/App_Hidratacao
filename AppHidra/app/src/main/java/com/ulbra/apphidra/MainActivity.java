package com.ulbra.apphidra;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

   private Button btnCalcular, btnInt, btnSed, btnMod;
private EditText txtkg, txtanos, txtml;
private TextView restanteResp, diariaResp, sugestaoResp
double extra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        txtkg = findViewById(R.id.txtkg); //atribuo a variável com o valor que representa o campo da tela com o id txtkg
        txtanos = findViewById(R.id.txtanos); //atribuo a variável com o valor que representa o campo da tela com o id txtanos
        txtml = findViewById(R.id.txtml); //atribuo a variável com o valor que representa o campo da tela com o id txtml
        restanteResp = findViewById(R.id.restanteResp); //atribuo a variável com o valor que representa o texto exibido.
        diariaResp = findViewById(R.id.diariaResp); //atribuo a variável com o valor que representa o texto exibido.
        sugestaoResp = findViewById(R.id.sugestaoResp); //atribuo a variável com o valor que representa o texto exibido.
        
        btnInt.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                double inte; //declarando a variável inte como double
                inte = 0; //atribuindo o valor zero para inte
                extra = inte;
            }
        });
        btnMod.setOnClickListener(new View.OnClickListener() {
@Override
            public void onClick(View v){
    double mod; //declarando a variável mod como double
    mod = 300; //atribuindo o valor trezentos para mod
extra = mod;
}
    });
        btnSed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double sed; //declarando a variável sed como double
                sed = 600; //atribuindo o valor seissentos para sed
                extra = sed;
            }
        });
btnCalcular.setOnClickListener(new View.OnClickListener(){
    @Override
    public void onClick(View v){
double kg, anos, ml, cb, sed, mod, inte, ct;
kg = Double.parseDouble(txtkg.getText().toString());
anos = Double.parseDouble(txtanos.getText().toString());
ml = Double.parseDouble(txtml.getText().toString());
cb = kg * 35;
ct = cb + extra;
    }





});
}
}