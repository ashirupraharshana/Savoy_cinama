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

public class frmiceCategory extends AppCompatActivity {

    DBIceKool myDB;
    EditText iceCATIDtxt,categoryNametxt;
    Button addCategorybtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_frmice_category);

        myDB=new DBIceKool(this);

        iceCATIDtxt=findViewById(R.id.txticeCATID);
        categoryNametxt=findViewById(R.id.txtIceCat);
        addCategorybtn=findViewById(R.id.btnAddCategory);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        addCategorybtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                boolean isInsert=myDB.addnewIcecreamCategory(iceCATIDtxt.getText().toString(),categoryNametxt.getText().toString());

                if(isInsert)
                {
                    Toast.makeText(frmiceCategory.this, "New Icecream Category Added", Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Toast.makeText(frmiceCategory.this, "Error in New Icecream Category Add", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}