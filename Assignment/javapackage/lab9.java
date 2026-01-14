package javapackage;
class DivisionByZero extends Exception{
    DivisionByZero(String msg){
        super(msg);
    }
}
public class lab9 {
    public static void main(String args[]){
        try{
            throw new DivisionByZero("/ by 0");
        }
        catch(DivisionByZero e){
            System.out.println("Inside catch block"+e);
        }
        finally{
            System.out.println("Inside finally");
        }
        System.out.println("Program still runs");
    }
}
