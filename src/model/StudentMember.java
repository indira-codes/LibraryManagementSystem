package model;

public class StudentMember extends Person{
    public StudentMember(int id, String name){
        super(id,name);
    }

    @Override
    public int getBorrowLimit(){
        return 3;
    }

}