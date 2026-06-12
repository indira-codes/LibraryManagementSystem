package model;
public class FacultyMember extends Person{
    public FacultyMember(int id, String name){
        super(id,name);
    }
    @Override
    public int getBorrowLimit(){
        return 5;
    }
}