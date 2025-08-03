package com.ritesh.collagelistapp;

public class Collage {

    String name, location;

    public Collage(String n, String l){
        this.name = n;
        this.location = l;
    }
    public String getName(){
        return this.name;
    }
    public String getLocation(){
        return this.location;    }
}
