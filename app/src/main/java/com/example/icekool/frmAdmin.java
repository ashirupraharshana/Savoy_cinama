package com.example.icekool;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class frmAdmin extends AppCompatActivity {

    ImageButton newUserbtn;
    ImageButton newIcecreambtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frm_admin);

        newUserbtn=findViewById(R.id.btnNewUser);
        newIcecreambtn=findViewById(R.id.btnIceCream);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        newUserbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewUser=new Intent(frmAdmin.this,frmNewUser.class);
                startActivity(tonewUser);
            }
        });

        newIcecreambtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent tonewIcecream=new Intent(frmAdmin.this,frmnewIcecream.class);
                startActivity(tonewIcecream);
            }
        });
    }
}