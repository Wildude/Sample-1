package main;

public class Carrot {
    private String name;
    public Carrot(String name){
        this.name = name;
    }
    public Carrot(){
        this.name = "unnamed";
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
}
