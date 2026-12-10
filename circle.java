public class circle extends shape
{
    private double radius;

    public circle(double radius) {
        setRadius(radius);

    }

    public double getRadius()
    {
        return radius;
    }
    public void setRadius(double radius)
    {
        if (radius>=0)
        {
             this.radius=radius;
        }
        else
        {
            System.out.println("Invalid number, Please enter number Enter an integer");

        }
    }

    @Override
    public double calculateArea()
    {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculateCircumference()
    {
        return 2 * Math.PI * radius;
    }
}