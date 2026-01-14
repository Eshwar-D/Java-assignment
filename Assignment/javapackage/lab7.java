package javapackage;
interface Resizable{
    void resizewidth(int width);
    void resizeheight(int height);
}
class rectangle implements Resizable{
    int width, height;
    rectangle(int w, int h){
        width = w;
        height = h;
    }
    public void resizewidth(int width){
        this.width = width;
    }
    public void resizeheight(int height){
        this.height = height;
    }
    public String toString(){
        return "rectangle[width = "+width + " height = "+height+"]";
    }
}
public class lab7 {
    public static void main(String args[]){
        rectangle r = new rectangle(5, 7);
        System.out.println(r.toString());
        System.out.println("Before resize "+r);
        r.resizewidth(10);
        r.resizeheight(20);
        System.out.println("After resize "+r);
    }
}
