public class Triangle extends shape {
    private double height;
    private double base;

    public Triangle(double height, double base)
    {
        setBase(base);
        setBase(height);

    }

    public double getHeight()
    {
        return height;
    }
    public double getBase()
    {
        return base;
    }
    public void setHeight(double height)
    {
        if(height>=0)
        {
            this.height = height;
        }
        else
        {
            System.out.println("Please enter a positive number");
        }
    }
    public void setBase(double base)
    {

        if(base>=0)
        {
            this.base=base;
        }
        else {
            System.out.println("Please enter a positive number");
        }
    }

    @Override
    public double calculateArea()
    {
        return (base * height) / 2;
    }


    @Override
    public double calculateCircumference()
    {
        return 3 * base;
    }
}