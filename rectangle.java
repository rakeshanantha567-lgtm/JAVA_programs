
import java.util.Scanner;

interface Resizable
{
    void resizeWidth(int width);
    void resizeHeight(int height);
}

class Rectangle implements Resizable
{
    int width, height;

    Rectangle(int w, int h)
    {
        width = w;
        height = h;
    }

    public void resizeWidth(int width)
    {
        this.width = width;
    }

    public void resizeHeight(int height)
    {
        this.height = height;
    }

    void display()
    {
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
    }
}

class ResizableDemo
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Rectangle r = new Rectangle(10, 5);

        System.out.println("Original Rectangle:");
        r.display();

        System.out.print("\nEnter new width: ");
        int w = sc.nextInt();

        System.out.print("Enter new height: ");
        int h = sc.nextInt();

        r.resizeWidth(w);
        r.resizeHeight(h);

        System.out.println("\nResized Rectangle:");
        r.display();

        sc.close();
    }
}
