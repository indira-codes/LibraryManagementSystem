
package model;
public abstract class Person{
    protected int id;
    protected String name;

    // constructor
    protected Person(int id, String name){
        this.id = id;
        this.name = name;
    }

    public abstract int getBorrowLimit();

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }
}
