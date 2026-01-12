package com.example.icekool;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class frmnewIcecream extends AppCompatActivity {
    DBIceKool myDB;
    EditText iceIDtxt,nametxt,flavourtxt,categorytxt,qtytxt,pricetxt;
    Button addnewIcecreambtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frmnew_icecream);

        iceIDtxt=findViewById(R.id.txticeID);
        nametxt=findViewById(R.id.txtIceName);
        flavourtxt=findViewById(R.id.txtIceflavour);
        categorytxt=findViewById(R.id.txtIceCategory);
        qtytxt=findViewById(R.id.txtIceQTY);
        pricetxt=findViewById(R.id.txtIceprice);

        addnewIcecreambtn=findViewById(R.id.btnAddIcecream);

        myDB=new DBIceKool(this);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addnewIcecreambtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                boolean isIcecreamInsert=myDB.addnewIcecream(iceIDtxt.getText().toString(),nametxt.getText().toString(),flavourtxt.getText().toString(),categorytxt.getText().toString(),qtytxt.getText().toString(),pricetxt.getText().toString());

                if(isIcecreamInsert)
                {
                    Toast.makeText(frmnewIcecream.this, "New Icecream Update", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(frmnewIcecream.this, "Error in New Icecream Add", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}