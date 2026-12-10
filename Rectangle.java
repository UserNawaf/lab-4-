public class  Rectangle extends shape {
    private double height;
    private double width;

    public Rectangle(double height, double width)
    {
        setWidth(width);
        setHeight(height);
    }

    public double getHeight()
    {
        return height;
    }
    public double getWidth()
    {
        return width;

    }
    public void setHeight(double height)
    {
        if(height>=0)
        {
            this.height=height;
        }
        else
        {
            System.out.println("Please enter a positive number");
        }
    }
    public void setWidth(double width)
    {

        if (width>=0)
        {
            this.width = width;

        }

        else {
            System.out.println("Please Enter a positive number");
        }
    }

    @Override
    public double calculateArea()
    {
        return height * width;
    }

    @Override
    public double calculateCircumference()
    {
        return 2 * (height + width);
    }
}
