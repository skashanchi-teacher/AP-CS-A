import java.util.Scanner;
//don't have to import anything that's in the same folder as the main method
public class App {

    public static void sum(int x, int y){
        System.out.println(x+y);
        //return x+y;
        //System.out.println(x);
    }
    public static void main(String[] args) {
        //Method Type 1
       Scanner s1 = new Scanner(System.in);
        s1.nextLine(); //not static (and in another file)

        //Method type 2
        System.out.println(sum(1,2)); //static in this current file
        int x = sum(1,2);
        sum(2,3); //static 
        int x = 44;
        int z = 6;
        System.out.println(x);

        //Method type 3
        
        double y = Math.pow(6,3);
        System.out.println(y);
        System.out.println(Math.pow(6,3)); //static in another file
        //System.out.println(Math.random());

        int q = 6;
        //r is a variable of type rectangle (we call it an object)
        Rectangle r = new Rectangle();
        Rectangle r1 = new Rectangle(1,2);
        double w = r1.calcArea();

        //r1 = Rectangle() **REMEMBER**
        System.out.println(r1.getLength());
        r1.setLength(17);
        w = r1.calcArea();
        System.out.println(w);
        //why is length private?
        //how can i make a work around?



        












        //System.out.println(r1.length);
        //System.out.println(r1.getLength());
        //r1.setLength(-20);
        //r1.length = -20;


        double w = r1.calcArea();
        System.out.println(w);

        System.out.println(r1.calcPerimeter());
       
        //calcArea is not static BECAUSE I will call it on a particular object
        //in this case, r.
        //to use a non static method, i have to create an object first

        //create a blueprint for circles that makes the following possible:
        Circle c1 = new Circle();
        Circle c2 = new Circle(10);
        System.out.println(c1.calcArea());







        /* 
        Rectangle r1 = new Rectangle();
        r1.calcArea();
        int x = 6;

        //method type 1 (not static )
        Scanner s1 = new Scanner(System.in); //not static
        //s1.nextLine(); //not a static method

        //method type 2
        System.out.println(Math.pow(2,6)); //static in another file
        System.out.println(Math.abs(-4));
*/
    }    
















/*
    public static void sumTwo(int x, int y){
        System.out.println(x+y);

    }
    public static void main(String[] args) {
        sumTwo(1,2);
        int x = 5;
        int y = 10;
        int z = ++x * ++y;

        System.out.println(z);
    }*/
}
