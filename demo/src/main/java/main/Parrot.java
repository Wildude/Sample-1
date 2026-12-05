package main;
//import org.springframework.stereotype.Component;

//import jakarta.annotation.PostConstruct;

//@Component // for stereotype annotations (bean registration)
public class Parrot {
    private String name;
    public Parrot(){
        this.name = "unnamed";
    }
    public Parrot(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }   
    public void setName(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return "Parrot [name=" + name + "]";
    }
    // @PostConstruct // for stereotype annotations (bean lifecycle callback)
    public void init() {
        this.name = "Kiki"; 
    }
}