package com.example.sharedpreferences;

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tv;
    EditText nom;
    Button btn;
    SharedPreferences sh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tv= (TextView) findViewById(R.id.tv);
        nom= (EditText) findViewById(R.id.nom);
        btn= (Button) findViewById(R.id.btn);

        sh=getSharedPreferences("MyPreferences",MODE_PRIVATE);

        if(sh.getString("nom","").isEmpty()){
            tv.setText("Bienvenue "+sh.getString("nom",""));
        }else{
            tv.setText("Bienvenue, invité");
        }

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = sh.edit();
                editor.putString("nom",nom.getText().toString());
                editor.commit();
                //pour mettre à jour instantanément l'affichage
                if(sh.getString("nom","")!=""){
                    tv.setText("Bienvenue "+sh.getString("nom",""));
                }else{
                    tv.setText("Bienvenue invité");
                }
            }
        });
    }
}
