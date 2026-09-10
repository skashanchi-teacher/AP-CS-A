public class Rectangle {
    //attributes (things every rectangle has)
    //also known as: instance variables
    private int length;
    private int width;

    //special method: constructor
    //first method in a reference type class
    //define the value for all the attributes of a rectangle
    public Rectangle(){
        length = 0;
        width = 0; 
    }

    //create a constructor with parameters
    //method overloading - 2 methods, same name, diff num of parameters
    public Rectangle(int x, int y){
        length = x;
        width = y;
    }
    //this is not a constructor, so it's not special
    //it needs descriptive words
    //this will only be called on a preexisting rectangle object, so it's not static
    public double calcArea(){
        return length*width;
    }

    public double calcPerimeter(){
        return 2*(length + width);
    }
    
}
