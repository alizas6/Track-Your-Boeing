package com.example.project3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class screenItemClicked extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_screen_item_clicked);

        int image=getIntent().getIntExtra("PLANE_IMAGE",0);
        String rarity=getIntent().getStringExtra("RARITY");
        String yrRelease=getIntent().getStringExtra("YEAR_OF_RELEASE");
        String speCharacteristics=getIntent().getStringExtra("SPECIAL_CHARACTERISTICS");

        //getting id froms the xml files
        ImageView planeImage=findViewById(R.id.planeIcon);
        TextView rarityText=findViewById(R.id.rarity);
        TextView yrReleaseText=findViewById(R.id.yrRelease);
        TextView descriptionText=findViewById(R.id.Charac);

        //now match the ids from textfile to the intent data
        planeImage.setImageResource(image);
        rarityText.setText(rarity);
        yrReleaseText.setText(yrRelease);
        descriptionText.setText(speCharacteristics);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    public void goToInfoScreen(View view) { //goes here first to setup the game info activity
        Intent intent = new Intent(screenItemClicked.this, infoScreen.class);
        startActivity(intent);
    }
}