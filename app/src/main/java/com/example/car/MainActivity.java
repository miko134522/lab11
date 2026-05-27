package com.example.car;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {


    private EditText etBrand;
    private EditText etModel;
    private EditText etProductionYear;
    private Button btnSubmit;
    private TextView tvResult;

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


        etBrand = findViewById(R.id.etBrand);
        etModel = findViewById(R.id.etModel);
        etProductionYear = findViewById(R.id.etProductionYear);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);


        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String brand = etBrand.getText().toString().trim();
                String model = etModel.getText().toString().trim();
                String yearString = etProductionYear.getText().toString().trim();


                if (brand.isEmpty() || model.isEmpty() || yearString.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Wypełnij wszystkie pola formularza!", Toast.LENGTH_SHORT).show();
                    return;
                }


                int productionYear = Integer.parseInt(yearString);


                Car myCar = new Car(brand, model, productionYear);


                tvResult.setText(myCar.getCarDetails());
            }
        });
    }
}