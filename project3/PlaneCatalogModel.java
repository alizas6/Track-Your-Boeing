package com.example.project3;

public class PlaneCatalogModel {
        String planeModel;


        //next variable declarations are for whne the user clicks each of the model in the recycle
        String rarity;
        String release;
        String description;

        int image;
    public PlaneCatalogModel(String planeModel,String rarity,String release,String description,int image) {
        this.planeModel = planeModel;
        this.rarity=rarity;
        this.release=release;
        this.description=description;
        this.image=image;
    }

    public String getPlaneModel() {
        return planeModel;
    }

    public String getRarity(){
        return rarity;
    }

    public String getRelease(){
        return release;
    }

    public String getDescription(){
        return description;
    }

    public int getImage(){return image;}
}
