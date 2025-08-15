package PojoAndBeanClasses;
/*
pojo class:-(Plain Old Java Object)
     A pojo class defined as a simple object its access anywhere without restriction then it is called
     pojo class.
     #Rules:-
         * the class name should be public
         * the properties are private(optional)
         * to set and get the values through setter and getters(optional)
         * it doesn't have any annotations
         * it doesn't have any implements interfaces
         * it doesn't have any extends classes
 */
public class Pojo {
    private int id;
    private String name;
    Pojo(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
}

