public class Rectangle {
    //attributes (things every rectangle has)
    //also known as: instance variables
    private int length;
    private int width;

    //special method: constructor
    //first method in a reference type class
    //define the value for all the attributes of a rectangle
    //default constructor: no parameters, sets attributes to benign values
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
        //System.out.println(length*width);
        return length*width;
    }

    public double calcPerimeter(){
        return 2*(length + width);
    }

    //getters and setters
    //accessors and mutators
    //these are public methods that allow us to see and modify private attributes
    //if we leave attributes public, they can be modified in main without any protection
    //beacuse an attribute has no protection against being set to values that might
    //not be valid. Thus, i delegate the setting to a public method with protection
    //and because i do that, the attribute is private so I also write a getter
    public int getLength(){
        return length;
    }

    public void setLength(int l){
        if(l>=0){
            length = l;
        }
    }
    
}
