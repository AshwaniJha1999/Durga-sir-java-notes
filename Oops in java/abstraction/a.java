abstract class shape{
    public abstract void draw();

    public void displayArea(){
        System.out.println("Area calculation in specific to each shape");
    }
}
class circle extends shape{

    private double redius;

    public circle(double redius)
    {
        this.redius=redius;
    }

    public void draw(){
        System.out.println("drawing circle");
    }
    public double calculateArea(){
        return Math.PI*redius*redius;
    }
}
class rectangle extends shape{
    private double length;
    private double width;

   public rectangle(double length, double width){
    this.length=length;
    this.width=width;

   }
   public void draw(){
    System.out.println("Drawing rectangle");
   }

   public double calculateArea(){
    return length*width;
   }
}
public class a{
    public static void main(String[] args) {
        circle circle=new circle(5);
        rectangle rectangle=new rectangle(10, 5);
    
    circle.draw();
        rectangle.draw();
        
        System.out.println("Area of Circle: " + circle.calculateArea());
        System.out.println("Area of Rectangle: " + rectangle.calculateArea());
        
        // Call method from abstract class
        circle.displayArea();
    }
}