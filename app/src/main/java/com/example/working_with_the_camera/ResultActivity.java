package com.example.working_with_the_camera;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    private TextView resultTextView;
    private ImageView resultImageView;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);


        resultTextView = findViewById(R.id.resultTextView);
        resultImageView = findViewById(R.id.resultImageView);
        backButton = findViewById(R.id.backButton);

        Intent intent = getIntent();
        String qrText = intent.getStringExtra("qr_text");

        displayContent(qrText);

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void displayContent(String qrText) {
        switch (qrText.toLowerCase()) {
            case "дом":
                resultTextView.setText("Дом");
                resultImageView.setImageResource(R.drawable.house);
                break;
            case "автомобиль":
                resultTextView.setText("Автомобиль");
                resultImageView.setImageResource(R.drawable.car);
                break;
            case "дерево":
                resultTextView.setText("Дерево");
                resultImageView.setImageResource(R.drawable.tree);
                break;
            case "солнце":
                resultTextView.setText("Солнце");
                resultImageView.setImageResource(R.drawable.sun);
                break;
            default:
                resultTextView.setText("Неизвестный QR-код: " + qrText);
                resultImageView.setImageResource(R.drawable.unknown);
                break;
        }
    }
}