import java.util.Scanner;
import java.util.InputMismatchException;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {



        // Test.
        //    circle c = new circle(5);
        //   Rectangle r = new Rectangle(4, 6);
        //  Triangle t = new Triangle(4, 6);

        //    c.setX(10);

try{
        System.out.println("========================================");
        System.out.println("              Welcome to.                ");
        System.out.println("========================================");

        Scanner input = new Scanner(System.in);
        System.out.println("Radius: ");
        double radius = input.nextDouble();
        circle c = new circle(radius);


        System.out.println("Rectangle height: ");
        double h1 = input.nextDouble();
        System.out.println("Rectangle width: ");
        double h2 = input.nextDouble();
        Rectangle r = new Rectangle(h1, h2);


        System.out.println("Triangle height: ");
        double t1 = input.nextDouble();
        System.out.println("Triangle width: ");
        double t2 = input.nextDouble();
        Triangle t = new Triangle(t1, t2);


        System.out.println("circle : " + c.calculateArea());
        System.out.println("circle : " + c.calculateCircumference());

        System.out.println("Rectangle height : " + r.calculateArea());
        System.out.println("Rectangle width : " + r.calculateCircumference());


        System.out.println("Triangle height : " + t.calculateArea());
        System.out.println("Triangle width : " +t.calculateCircumference());
}
    
        catch (InputMismatchException e){
    System.out.println("Numbers only please");

        }






        /*  TEST
        System.out.println("Circle radius:" + c.getRadius());
        System.out.println("Circle area " + c.calculateArea());

        System.out.println("Rectangle area: " + r.calculateArea());
        System.out.println("Rectangle circumference: " + r.calculateCircumference());

        System.out.println("Triangle area: " + t.calculateArea());
        System.out.println("Triangle circumference: + t.calculateCircumference());
        */

    }
    }

