public class Circle {
    private int radius;

    //default constructor
    public Circle(){
        radius = 0;
    }
    //method overloading
    //another method of the same name but different number of parameters
    //x is a parameter
    //parameters are anything in the () after a method
    public Circle(int x){
        radius = x;
    }

    public double calcArea(){
        return Math.pow(radius,2)*Math.PI;
    }
}
