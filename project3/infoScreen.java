package com.example.project3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class infoScreen extends AppCompatActivity implements RecyclerViewInterface{

    ArrayList<PlaneCatalogModel> planemodelList= new ArrayList<>(); //will hold all the models the user can click in recycle view

    //list for images
    int[] planeModelImages={R.drawable.b1,R.drawable.b2,R.drawable.b3,R.drawable.b4,R.drawable.b5,R.drawable.b6};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_info_screen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RecyclerView recyclerView=findViewById(R.id.planeModelRecyclerView);
        setPlanemodelList();
        Plane_RecyclerViewAdapter adapter=new Plane_RecyclerViewAdapter(this,planemodelList,this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setPlanemodelList(){//logic to fill out the array we declared to hold out plane models. this will be used to display all the models declared in strings.xml
        String [] planeNames=getResources().getStringArray(R.array.listOfPlaneModels);
        String [] rarityList=getResources().getStringArray(R.array.rarityList);
        String [] releaseDate = getResources().getStringArray(R.array.yearReleaseDateList);
        String [] descriptionList=getResources().getStringArray(R.array.characterlisticsList);
        //loop thorugh every list and create a planemodel
        for(int i=0;i<planeNames.length;i++){
            planemodelList.add(new PlaneCatalogModel(planeNames[i],rarityList[i],releaseDate[i],descriptionList[i],planeModelImages[i]));
        }
    }

    @Override
    public void clickItem(int position) {//need to write code here to react to the click of each item
        //here were going to pass all the information we gained on this screen on to the screens for each of the recycle views for each plane model
        Intent intent=new Intent(infoScreen.this,screenItemClicked.class);
        intent.putExtra("PLANE_IMAGE",planemodelList.get(position).getImage());
        intent.putExtra("RARITY",planemodelList.get(position).getRarity());
        intent.putExtra("YEAR_OF_RELEASE",planemodelList.get(position).getRelease());
        intent.putExtra("SPECIAL_CHARACTERISTICS",planemodelList.get(position).getDescription());
        startActivity(intent);
    }

    public void goToInfoScreen(View view) { //goes here first to setup the game info activity
        Intent intent = new Intent(infoScreen.this, ThirdScreen.class);
        startActivity(intent);
    }
}