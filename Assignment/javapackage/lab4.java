package javapackage;
class mypoint {
    int x,y;
    mypoint (){
        x=y=0;
    }
    mypoint(int x, int y){
        this.x=x;
        this.y=y;
    }
    void setxy(int a, int b){
        x=a;
        y=b;
    }
    int [] getxy(){
       return new int [] {x,y}; 
    }
    public String toString(){
        return "("+x+","+y+")";
    }
    double distance(int x, int y){
        double xdif=this.x-x;
        double ydif=this.y-y;
        return Math.sqrt(xdif*xdif+ydif*ydif);
    }
    double distance(){
        return distance(0,0);
    }
    double distance(mypoint another){
        return distance(another.x,another.y);
    }
}
public class lab4 {
    public static void main(String args[]){
    mypoint p1 = new mypoint(3,4);
    mypoint p2 = new mypoint();
    p2.setxy(7,8);
    System.out.println("p1.x = "+p1.getxy()[0]);
    System.out.println("p1.y = "+p1.getxy()[1]);
    System.out.println(p1);
    System.out.println(p2.toString());
    System.out.printf("distance = %.2f",p1.distance(6,7));
    System.out.printf("\ndistance = %.2f",p1.distance());
    System.out.printf("\ndistance = %.2f",p1.distance(p2));
    }
}
