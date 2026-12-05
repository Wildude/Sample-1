package main;
//import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
//import org.springframework.beans.factory.annotation.Qualifier;
@Component
public class Person {
    private String name;
    // @Autowired // for field injection (no final fields allowed <compile error>)
    private Parrot parrot;
    
    public Person(){
        this.name = "nameless";
        parrot = null;
    }
    // @Autowired // for constructor injection (final fields allowed).
    // the identifier can be used to specify which bean to inject (for when multiple beans exist).
    // if this is the only constructor (@Autowired is optional), and
    // if there's a bean with the same name as the parameter, it will be injected by default.
    // @Qualifier("parrot1") can also be used, but still if this is the only constructor.
    public Person(Parrot parrot){
        this.name = "nameless";
        this.parrot = parrot;
    }
    
    public Person(String name, Parrot parrot){
        this.name = name;
        this.parrot = parrot;
    }
    public Person(String name){
        this.name = name;
        this.parrot = null;
    }
    
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    //@Autowired // for setter injection (final fields not allowed) (worst practice)
    public void setParrot(Parrot parrot){
        this.parrot = parrot;
    }
    public Parrot getParrot(){
        return this.parrot;
    }
}